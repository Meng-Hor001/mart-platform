package kh.edu.istad.platform.order.domain.service;

import kh.edu.istad.platform.domain.valueobject.ProductId;
import kh.edu.istad.platform.order.domain.entity.Business;
import kh.edu.istad.platform.order.domain.entity.Customer;
import kh.edu.istad.platform.order.domain.entity.Order;
import kh.edu.istad.platform.order.domain.entity.OrderItem;
import kh.edu.istad.platform.order.domain.entity.Product;
import kh.edu.istad.platform.order.domain.event.OrderCancelledEvent;
import kh.edu.istad.platform.order.domain.event.OrderCreatedEvent;
import kh.edu.istad.platform.order.domain.event.OrderPaidEvent;
import kh.edu.istad.platform.order.domain.exception.OrderDomainException;

import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class OrderDomainServiceImpl implements OrderDomainService {
    private static final ZoneId UTC = ZoneId.of("UTC");

    @Override
    public OrderCreatedEvent validateAndInitiateOrder(Order order, Customer customer, Business business) {
        validateCustomer(customer);
        validateBusiness(business);
        setOrderProductInformation(order, business);
        order.validateOrder();
        order.initializeOrder();
        return new OrderCreatedEvent(order, now());
    }

    @Override
    public OrderPaidEvent payOrder(Order order) {
        order.pay();
        return new OrderPaidEvent(order, now());
    }

    @Override
    public void approveOrder(Order order) {
        order.approve();
    }

    @Override
    public OrderCancelledEvent cancelOrderPayment(Order order, List<String> failureMessages) {
        order.initCancel(failureMessages);
        return new OrderCancelledEvent(order, now());
    }

    @Override
    public void cancelOrder(Order order, List<String> failureMessages) {
        order.cancel(failureMessages);
    }

    private void validateCustomer(Customer customer) {
        if (!customer.isActive()) {
            throw new OrderDomainException("Customer " + customer.getId().id() + " is not active");
        }
    }

    private void validateBusiness(Business business) {
        if (!business.isActive()) {
            throw new OrderDomainException("Business " + business.getId().id() + " is not active");
        }
    }

    private void setOrderProductInformation(Order order, Business business) {
        Map<ProductId, Product> businessProducts = business.getProducts().stream()
                .collect(Collectors.toMap(Product::getId, Function.identity(), (a, b) -> a));

        for (OrderItem item : order.getItems()) {
            Product orderProduct = item.getProduct();
            Product confirmed = businessProducts.get(orderProduct.getId());
            if (confirmed == null) {
                throw new OrderDomainException("Product " + orderProduct.getId().id()
                        + " does not belong to business " + business.getId().id());
            }
            orderProduct.updateWithConfirmedNameAndPrice(confirmed.getName(), confirmed.getPrice());
        }
    }

    private ZonedDateTime now() {
        return ZonedDateTime.now(UTC);
    }
}
