package kh.edu.istad.platform.order.domain.entity;

import kh.edu.istad.platform.domain.entity.AggregateRoot;
import kh.edu.istad.platform.domain.valueobject.BusinessId;
import kh.edu.istad.platform.domain.valueobject.CustomerId;
import kh.edu.istad.platform.domain.valueobject.Money;
import kh.edu.istad.platform.domain.valueobject.OrderId;
import kh.edu.istad.platform.order.domain.exception.OrderDomainException;
import kh.edu.istad.platform.order.domain.valueobject.OrderItemId;
import kh.edu.istad.platform.order.domain.valueobject.OrderStatus;
import kh.edu.istad.platform.order.domain.valueobject.StreetAddress;
import kh.edu.istad.platform.order.domain.valueobject.TrackingId;

import java.util.ArrayList;
import java.util.List;

public class Order extends AggregateRoot<OrderId> {
    private final CustomerId customerId;
    private final BusinessId businessId;
    private final StreetAddress deliveryAddress;
    private final Money price;
    private final List<OrderItem> items;
    private TrackingId trackingId;
    private OrderStatus orderStatus;
    private List<String> failureMessages;

    public void validateOrder() {
        validateInitialOrder();
        validateTotalPrice();
        validateItemsPrice();
    }

    public void initializeOrder() {
        setId(OrderId.generate());
        trackingId = TrackingId.generate();
        orderStatus = OrderStatus.PENDING;
        long itemId = 1;
        for (OrderItem item : items) {
            item.initializeOrderItem(getId(), new OrderItemId(itemId++));
        }
    }

    public void pay() {
        if (orderStatus != OrderStatus.PENDING) {
            throw new OrderDomainException("Order is not in correct state for pay operation: " + orderStatus);
        }
        orderStatus = OrderStatus.PAID;
    }

    public void approve() {
        if (orderStatus != OrderStatus.PAID) {
            throw new OrderDomainException("Order is not in correct state for approve operation: " + orderStatus);
        }
        orderStatus = OrderStatus.APPROVED;
    }

    public void initCancel(List<String> messages) {
        if (orderStatus != OrderStatus.PAID) {
            throw new OrderDomainException("Order is not in correct state for initCancel operation: " + orderStatus);
        }
        orderStatus = OrderStatus.CANCELLING;
        addFailureMessages(messages);
    }

    public void cancel(List<String> messages) {
        if (orderStatus != OrderStatus.PENDING && orderStatus != OrderStatus.CANCELLING) {
            throw new OrderDomainException("Order is not in correct state for cancel operation: " + orderStatus);
        }
        orderStatus = OrderStatus.CANCELED;
        addFailureMessages(messages);
    }

    private void validateInitialOrder() {
        if (getId() != null || orderStatus != null) {
            throw new OrderDomainException("Order is not in correct state for initialization");
        }
        if (customerId == null || businessId == null) {
            throw new OrderDomainException("customerId and businessId must not be null");
        }
        if (deliveryAddress == null) {
            throw new OrderDomainException("Delivery address must not be null");
        }
        if (items == null || items.isEmpty()) {
            throw new OrderDomainException("Order must contain at least one item");
        }
    }

    private void validateTotalPrice() {
        if (price == null || !price.isGreaterThanZero()) {
            throw new OrderDomainException("Total price must be greater than zero");
        }
    }

    private void validateItemsPrice() {
        Money itemsTotal = Money.ZERO;
        for (OrderItem item : items) {
            if (item.getQuantity() <= 0) {
                throw new OrderDomainException("Quantity must be greater than zero for product "
                        + item.getProduct().getId().id());
            }
            if (!item.isPriceValid()) {
                throw new OrderDomainException("Order item price " + amountOf(item.getPrice())
                        + " is not valid for product " + item.getProduct().getId().id());
            }
            itemsTotal = itemsTotal.add(item.getSubTotal());
        }
        if (!price.equals(itemsTotal)) {
            throw new OrderDomainException("Total price " + price.amount()
                    + " is not equal to order items total " + itemsTotal.amount());
        }
    }

    private static Object amountOf(Money money) {
        return money == null ? null : money.amount();
    }

    private void addFailureMessages(List<String> messages) {
        if (messages == null) {
            return;
        }
        messages.stream()
                .filter(message -> message != null && !message.isBlank())
                .forEach(failureMessages::add);
    }

    private Order(Builder builder) {
        setId(builder.id);
        this.customerId = builder.customerId;
        this.businessId = builder.businessId;
        this.deliveryAddress = builder.deliveryAddress;
        this.price = builder.price;
        this.items = builder.items == null ? new ArrayList<>() : new ArrayList<>(builder.items);
        this.trackingId = builder.trackingId;
        this.orderStatus = builder.orderStatus;
        this.failureMessages = builder.failureMessages == null
                ? new ArrayList<>() : new ArrayList<>(builder.failureMessages);
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {
        private OrderId id;
        private CustomerId customerId;
        private BusinessId businessId;
        private StreetAddress deliveryAddress;
        private Money price;
        private List<OrderItem> items;
        private TrackingId trackingId;
        private OrderStatus orderStatus;
        private List<String> failureMessages;

        private Builder() {
        }

        public Builder id(OrderId val) {
            id = val;
            return this;
        }

        public Builder customerId(CustomerId val) {
            customerId = val;
            return this;
        }

        public Builder businessId(BusinessId val) {
            businessId = val;
            return this;
        }

        public Builder deliveryAddress(StreetAddress val) {
            deliveryAddress = val;
            return this;
        }

        public Builder price(Money val) {
            price = val;
            return this;
        }

        public Builder items(List<OrderItem> val) {
            items = val;
            return this;
        }

        public Builder trackingId(TrackingId val) {
            trackingId = val;
            return this;
        }

        public Builder orderStatus(OrderStatus val) {
            orderStatus = val;
            return this;
        }

        public Builder failureMessages(List<String> val) {
            failureMessages = val;
            return this;
        }

        public Order build() {
            return new Order(this);
        }
    }

    public CustomerId getCustomerId() {
        return customerId;
    }

    public BusinessId getBusinessId() {
        return businessId;
    }

    public StreetAddress getDeliveryAddress() {
        return deliveryAddress;
    }

    public Money getPrice() {
        return price;
    }

    public List<OrderItem> getItems() {
        return List.copyOf(items);
    }

    public TrackingId getTrackingId() {
        return trackingId;
    }

    public OrderStatus getOrderStatus() {
        return orderStatus;
    }

    public List<String> getFailureMessages() {
        return List.copyOf(failureMessages);
    }
}
