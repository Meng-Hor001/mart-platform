import json
import sys
from http.server import BaseHTTPRequestHandler, HTTPServer
from urllib.parse import urlparse

MEMBER          = "11111111-1111-1111-1111-111111111111"   # active, limit 5, no fines
MEMBER_INACTIVE = "77777777-7777-7777-7777-777777777777"   # active = false
MEMBER_FINES    = "88888888-8888-8888-8888-888888888888"   # unpaid fines 5.00

BOOK   = "22222222-2222-2222-2222-222222222222"            # "Clean Code"
COPY   = "33333333-3333-3333-3333-333333333333"            # available
COPY_2 = "44444444-4444-4444-4444-444444444444"            # available
RACE   = "66666666-6666-6666-6666-666666666666"            # available, but PATCH answers 409

MEMBERS = {
    MEMBER:          {"memberId": MEMBER,          "active": True,  "borrowLimit": 5, "unpaidFines": 0},
    MEMBER_INACTIVE: {"memberId": MEMBER_INACTIVE, "active": False, "borrowLimit": 5, "unpaidFines": 0},
    MEMBER_FINES:    {"memberId": MEMBER_FINES,    "active": True,  "borrowLimit": 5, "unpaidFines": 5.00},
}


class Handler(BaseHTTPRequestHandler):
    protocol_version = "HTTP/1.1"

    def send(self, code, body=None):
        data = b"" if body is None else json.dumps(body).encode()
        self.send_response(code)
        self.send_header("Content-Type", "application/json")
        self.send_header("Content-Length", str(len(data)))
        self.end_headers()
        self.wfile.write(data)

    def do_GET(self):
        path = urlparse(self.path).path
        if path.startswith("/api/members/"):
            member = MEMBERS.get(path.rsplit("/", 1)[-1])
            return self.send(200, member) if member else self.send(404, {"detail": "member not found"})
        if path == "/api/catalog/books":
            return self.send(200, [{
                "bookId": BOOK,
                "title": "Clean Code",
                "availableCopies": [COPY, COPY_2, RACE],
                "replacementCost": 20.00,
            }])
        self.send(404, {"detail": "unknown path"})

    def do_PATCH(self):
        body = self.rfile.read(int(self.headers.get("Content-Length", 0))).decode()
        if RACE in body:
            return self.send(409, {"detail": "copy already borrowed"})
        self.send(200)

    def log_message(self, fmt, *args):
        print(f"[{self.server.server_port}] {self.command} {self.path}  ->  {args[1] if len(args) > 1 else ''}",
              flush=True)


if __name__ == "__main__":
    port = int(sys.argv[1]) if len(sys.argv) > 1 else 9200
    print(f"fake upstream running on http://localhost:{port}  (Ctrl+C to stop)", flush=True)
    HTTPServer(("127.0.0.1", port), Handler).serve_forever()