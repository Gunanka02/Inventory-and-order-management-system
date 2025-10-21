import com.sun.net.httpserver.HttpServer;
import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpExchange;
import java.io.*;
import java.net.InetSocketAddress;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

public class SimpleInventoryServer {
    private static Map<String, Object> products = new ConcurrentHashMap<>();
    private static Map<String, Object> orders = new ConcurrentHashMap<>();
    private static Map<String, Object> suppliers = new ConcurrentHashMap<>();
    private static Map<String, String> users = new ConcurrentHashMap<>();
    
    static {
        users.put("admin", "admin123");
        users.put("staff", "staff123");
        
        // Add 15 sample products
        products.put("1", "{\"id\":\"1\",\"name\":\"Samsung Galaxy S23\",\"sku\":\"SGS23-001\",\"price\":75000,\"stock\":25}");
        products.put("2", "{\"id\":\"2\",\"name\":\"Apple iPhone 14\",\"sku\":\"IP14-002\",\"price\":85000,\"stock\":15}");
        products.put("3", "{\"id\":\"3\",\"name\":\"Dell Laptop XPS 13\",\"sku\":\"DL-XPS13\",\"price\":120000,\"stock\":10}");
        products.put("4", "{\"id\":\"4\",\"name\":\"HP Printer LaserJet\",\"sku\":\"HP-LJ001\",\"price\":25000,\"stock\":8}");
        products.put("5", "{\"id\":\"5\",\"name\":\"Sony Headphones WH-1000XM4\",\"sku\":\"SN-WH1000\",\"price\":30000,\"stock\":20}");
        products.put("6", "{\"id\":\"6\",\"name\":\"LG Smart TV 55 inch\",\"sku\":\"LG-TV55\",\"price\":65000,\"stock\":12}");
        products.put("7", "{\"id\":\"7\",\"name\":\"Canon DSLR Camera\",\"sku\":\"CN-DSLR\",\"price\":55000,\"stock\":6}");
        products.put("8", "{\"id\":\"8\",\"name\":\"Microsoft Surface Pro\",\"sku\":\"MS-SP001\",\"price\":95000,\"stock\":14}");
        products.put("9", "{\"id\":\"9\",\"name\":\"Xiaomi Mi Band 7\",\"sku\":\"XM-MB7\",\"price\":3500,\"stock\":50}");
        products.put("10", "{\"id\":\"10\",\"name\":\"JBL Bluetooth Speaker\",\"sku\":\"JBL-BT001\",\"price\":8500,\"stock\":30}");
        products.put("11", "{\"id\":\"11\",\"name\":\"Lenovo ThinkPad E14\",\"sku\":\"LN-TP-E14\",\"price\":65000,\"stock\":18}");
        products.put("12", "{\"id\":\"12\",\"name\":\"Asus Gaming Monitor\",\"sku\":\"AS-GM001\",\"price\":35000,\"stock\":22}");
        products.put("13", "{\"id\":\"13\",\"name\":\"Logitech Wireless Mouse\",\"sku\":\"LG-WM001\",\"price\":2500,\"stock\":45}");
        products.put("14", "{\"id\":\"14\",\"name\":\"Samsung SSD 1TB\",\"sku\":\"SM-SSD1TB\",\"price\":12000,\"stock\":35}");
        products.put("15", "{\"id\":\"15\",\"name\":\"Apple AirPods Pro\",\"sku\":\"AP-AIRPRO\",\"price\":25000,\"stock\":28}");
        
        // Add 15 sample orders
        orders.put("1", "{\"id\":\"1\",\"orderNumber\":\"ORD-001\",\"customer\":\"Rajesh Kumar\",\"total\":75000,\"status\":\"DELIVERED\"}");
        orders.put("2", "{\"id\":\"2\",\"orderNumber\":\"ORD-002\",\"customer\":\"Priya Sharma\",\"total\":85000,\"status\":\"SHIPPED\"}");
        orders.put("3", "{\"id\":\"3\",\"orderNumber\":\"ORD-003\",\"customer\":\"Amit Singh\",\"total\":120000,\"status\":\"PROCESSING\"}");
        orders.put("4", "{\"id\":\"4\",\"orderNumber\":\"ORD-004\",\"customer\":\"Sunita Patel\",\"total\":25000,\"status\":\"PENDING\"}");
        orders.put("5", "{\"id\":\"5\",\"orderNumber\":\"ORD-005\",\"customer\":\"Vikram Gupta\",\"total\":30000,\"status\":\"DELIVERED\"}");
        orders.put("6", "{\"id\":\"6\",\"orderNumber\":\"ORD-006\",\"customer\":\"Neha Agarwal\",\"total\":65000,\"status\":\"SHIPPED\"}");
        orders.put("7", "{\"id\":\"7\",\"orderNumber\":\"ORD-007\",\"customer\":\"Rohit Mehta\",\"total\":55000,\"status\":\"PROCESSING\"}");
        orders.put("8", "{\"id\":\"8\",\"orderNumber\":\"ORD-008\",\"customer\":\"Kavya Reddy\",\"total\":95000,\"status\":\"PENDING\"}");
        orders.put("9", "{\"id\":\"9\",\"orderNumber\":\"ORD-009\",\"customer\":\"Arjun Nair\",\"total\":3500,\"status\":\"DELIVERED\"}");
        orders.put("10", "{\"id\":\"10\",\"orderNumber\":\"ORD-010\",\"customer\":\"Deepika Joshi\",\"total\":8500,\"status\":\"SHIPPED\"}");
        orders.put("11", "{\"id\":\"11\",\"orderNumber\":\"ORD-011\",\"customer\":\"Sanjay Verma\",\"total\":65000,\"status\":\"PROCESSING\"}");
        orders.put("12", "{\"id\":\"12\",\"orderNumber\":\"ORD-012\",\"customer\":\"Anita Rao\",\"total\":35000,\"status\":\"PENDING\"}");
        orders.put("13", "{\"id\":\"13\",\"orderNumber\":\"ORD-013\",\"customer\":\"Manoj Tiwari\",\"total\":2500,\"status\":\"DELIVERED\"}");
        orders.put("14", "{\"id\":\"14\",\"orderNumber\":\"ORD-014\",\"customer\":\"Pooja Bansal\",\"total\":12000,\"status\":\"SHIPPED\"}");
        orders.put("15", "{\"id\":\"15\",\"orderNumber\":\"ORD-015\",\"customer\":\"Karan Malhotra\",\"total\":25000,\"status\":\"PROCESSING\"}");
        
        // Add 15 sample suppliers
        suppliers.put("1", "{\"id\":\"1\",\"name\":\"Tech Solutions Pvt Ltd\",\"contact\":\"Ramesh Gupta\",\"email\":\"ramesh@techsolutions.in\",\"phone\":\"+91-9876543210\"}");
        suppliers.put("2", "{\"id\":\"2\",\"name\":\"Digital World Electronics\",\"contact\":\"Suresh Kumar\",\"email\":\"suresh@digitalworld.in\",\"phone\":\"+91-9876543211\"}");
        suppliers.put("3", "{\"id\":\"3\",\"name\":\"Mumbai Electronics Hub\",\"contact\":\"Pradeep Shah\",\"email\":\"pradeep@mumbaielectronics.in\",\"phone\":\"+91-9876543212\"}");
        suppliers.put("4", "{\"id\":\"4\",\"name\":\"Delhi Computer Mart\",\"contact\":\"Ajay Sharma\",\"email\":\"ajay@delhicomputers.in\",\"phone\":\"+91-9876543213\"}");
        suppliers.put("5", "{\"id\":\"5\",\"name\":\"Bangalore Tech Supplies\",\"contact\":\"Venkat Rao\",\"email\":\"venkat@bangaloretech.in\",\"phone\":\"+91-9876543214\"}");
        suppliers.put("6", "{\"id\":\"6\",\"name\":\"Chennai Electronics Store\",\"contact\":\"Murugan S\",\"email\":\"murugan@chennaielectronics.in\",\"phone\":\"+91-9876543215\"}");
        suppliers.put("7", "{\"id\":\"7\",\"name\":\"Hyderabad IT Solutions\",\"contact\":\"Krishna Reddy\",\"email\":\"krishna@hyderabadit.in\",\"phone\":\"+91-9876543216\"}");
        suppliers.put("8", "{\"id\":\"8\",\"name\":\"Pune Digital Systems\",\"contact\":\"Sachin Patil\",\"email\":\"sachin@punedigital.in\",\"phone\":\"+91-9876543217\"}");
        suppliers.put("9", "{\"id\":\"9\",\"name\":\"Kolkata Tech Distributors\",\"contact\":\"Subhash Bose\",\"email\":\"subhash@kolkatatech.in\",\"phone\":\"+91-9876543218\"}");
        suppliers.put("10", "{\"id\":\"10\",\"name\":\"Ahmedabad Electronics\",\"contact\":\"Bharat Patel\",\"email\":\"bharat@ahmedabadelectronics.in\",\"phone\":\"+91-9876543219\"}");
        suppliers.put("11", "{\"id\":\"11\",\"name\":\"Jaipur Computer World\",\"contact\":\"Mahesh Agarwal\",\"email\":\"mahesh@jaipurcomputers.in\",\"phone\":\"+91-9876543220\"}");
        suppliers.put("12", "{\"id\":\"12\",\"name\":\"Lucknow IT Hub\",\"contact\":\"Rajesh Mishra\",\"email\":\"rajesh@lucknowit.in\",\"phone\":\"+91-9876543221\"}");
        suppliers.put("13", "{\"id\":\"13\",\"name\":\"Indore Tech Mart\",\"contact\":\"Vikash Jain\",\"email\":\"vikash@indoretech.in\",\"phone\":\"+91-9876543222\"}");
        suppliers.put("14", "{\"id\":\"14\",\"name\":\"Chandigarh Electronics\",\"contact\":\"Harpreet Singh\",\"email\":\"harpreet@chandigarhelectronics.in\",\"phone\":\"+91-9876543223\"}");
        suppliers.put("15", "{\"id\":\"15\",\"name\":\"Kochi Digital Store\",\"contact\":\"Ravi Nair\",\"email\":\"ravi@kochidigital.in\",\"phone\":\"+91-9876543224\"}");
    }

    public static void main(String[] args) throws IOException {
        HttpServer server = HttpServer.create(new InetSocketAddress(8888), 0);
        
        server.createContext("/", new StaticHandler());
        server.createContext("/api/auth/signin", new LoginHandler());
        server.createContext("/api/products", new ProductHandler());
        server.createContext("/api/orders", new OrderHandler());
        server.createContext("/api/suppliers", new SupplierHandler());
        
        server.setExecutor(null);
        server.start();
        System.out.println("Server started on http://localhost:8888");
        System.out.println("Login with: admin/admin123 or staff/staff123");
    }

    static class StaticHandler implements HttpHandler {
        public void handle(HttpExchange exchange) throws IOException {
            String response = """
                <!DOCTYPE html>
                <html>
                <head>
                    <title>Inventory Management System</title>
                    <style>
                        body { font-family: Arial, sans-serif; margin: 40px; }
                        .container { max-width: 800px; margin: 0 auto; }
                        .login-form { background: #f5f5f5; padding: 20px; border-radius: 5px; }
                        .dashboard { display: none; }
                        .card { background: white; padding: 20px; margin: 10px 0; border: 1px solid #ddd; border-radius: 5px; }
                        .btn { background: #007bff; color: white; padding: 10px 20px; border: none; border-radius: 3px; cursor: pointer; }
                        .btn:hover { background: #0056b3; }
                        table { width: 100%; border-collapse: collapse; margin: 10px 0; }
                        th, td { border: 1px solid #ddd; padding: 8px; text-align: left; }
                        th { background-color: #f2f2f2; }
                        .stats { display: flex; gap: 20px; }
                        .stat-card { flex: 1; background: #e3f2fd; padding: 15px; border-radius: 5px; text-align: center; }
                    </style>
                </head>
                <body>
                    <div class="container">
                        <h1>Inventory Management System</h1>
                        
                        <div id="loginSection" class="login-form">
                            <h2>Login</h2>
                            <input type="text" id="username" placeholder="Username" value="admin">
                            <input type="password" id="password" placeholder="Password" value="admin123">
                            <button class="btn" onclick="login()">Login</button>
                        </div>

                        <div id="dashboard" class="dashboard">
                            <div style="display: flex; justify-content: space-between; align-items: center;">
                                <h2>Dashboard</h2>
                                <button class="btn" onclick="logout()">Logout</button>
                            </div>
                            
                            <div class="stats">
                                <div class="stat-card">
                                    <h3 id="productCount">0</h3>
                                    <p>Total Products</p>
                                </div>
                                <div class="stat-card">
                                    <h3 id="orderCount">0</h3>
                                    <p>Total Orders</p>
                                </div>
                                <div class="stat-card">
                                    <h3 id="supplierCount">0</h3>
                                    <p>Total Suppliers</p>
                                </div>
                            </div>

                            <div class="card">
                                <h3>Products</h3>
                                <button class="btn" onclick="addProduct()">Add Product</button>
                                <table id="productsTable">
                                    <thead>
                                        <tr><th>Name</th><th>SKU</th><th>Price</th><th>Stock</th><th>Actions</th></tr>
                                    </thead>
                                    <tbody></tbody>
                                </table>
                            </div>

                            <div class="card">
                                <h3>Orders</h3>
                                <button class="btn" onclick="addOrder()">Add Order</button>
                                <table id="ordersTable">
                                    <thead>
                                        <tr><th>Order #</th><th>Customer</th><th>Total</th><th>Status</th><th>Actions</th></tr>
                                    </thead>
                                    <tbody></tbody>
                                </table>
                            </div>

                            <div class="card">
                                <h3>Suppliers</h3>
                                <button class="btn" onclick="addSupplier()">Add Supplier</button>
                                <table id="suppliersTable">
                                    <thead>
                                        <tr><th>Name</th><th>Contact</th><th>Email</th><th>Phone</th><th>Actions</th></tr>
                                    </thead>
                                    <tbody></tbody>
                                </table>
                            </div>
                        </div>
                    </div>

                    <script>
                        let currentUser = null;

                        function login() {
                            const username = document.getElementById('username').value;
                            const password = document.getElementById('password').value;
                            
                            fetch('/api/auth/signin', {
                                method: 'POST',
                                headers: {'Content-Type': 'application/json'},
                                body: JSON.stringify({username, password})
                            })
                            .then(response => response.json())
                            .then(data => {
                                if (data.success) {
                                    currentUser = data.user;
                                    document.getElementById('loginSection').style.display = 'none';
                                    document.getElementById('dashboard').style.display = 'block';
                                    loadDashboard();
                                } else {
                                    alert('Invalid credentials');
                                }
                            });
                        }

                        function logout() {
                            currentUser = null;
                            document.getElementById('loginSection').style.display = 'block';
                            document.getElementById('dashboard').style.display = 'none';
                        }

                        function loadDashboard() {
                            loadProducts();
                            loadOrders();
                            loadSuppliers();
                        }

                        function loadProducts() {
                            fetch('/api/products')
                            .then(response => response.json())
                            .then(products => {
                                document.getElementById('productCount').textContent = products.length;
                                const tbody = document.querySelector('#productsTable tbody');
                                tbody.innerHTML = '';
                                products.forEach(product => {
                                    tbody.innerHTML += `
                                        <tr>
                                            <td>${product.name}</td>
                                            <td>${product.sku}</td>
                                            <td>₹${product.price}</td>
                                            <td>${product.stock}</td>
                                            <td><button class="btn" onclick="deleteProduct('${product.id}')">Delete</button></td>
                                        </tr>
                                    `;
                                });
                            });
                        }

                        function loadOrders() {
                            fetch('/api/orders')
                            .then(response => response.json())
                            .then(orders => {
                                document.getElementById('orderCount').textContent = orders.length;
                                const tbody = document.querySelector('#ordersTable tbody');
                                tbody.innerHTML = '';
                                orders.forEach(order => {
                                    tbody.innerHTML += `
                                        <tr>
                                            <td>${order.orderNumber}</td>
                                            <td>${order.customer}</td>
                                            <td>₹${order.total}</td>
                                            <td>${order.status}</td>
                                            <td><button class="btn" onclick="deleteOrder('${order.id}')">Delete</button></td>
                                        </tr>
                                    `;
                                });
                            });
                        }

                        function loadSuppliers() {
                            fetch('/api/suppliers')
                            .then(response => response.json())
                            .then(suppliers => {
                                document.getElementById('supplierCount').textContent = suppliers.length;
                                const tbody = document.querySelector('#suppliersTable tbody');
                                tbody.innerHTML = '';
                                suppliers.forEach(supplier => {
                                    tbody.innerHTML += `
                                        <tr>
                                            <td>${supplier.name}</td>
                                            <td>${supplier.contact}</td>
                                            <td>${supplier.email}</td>
                                            <td>${supplier.phone}</td>
                                            <td><button class="btn" onclick="deleteSupplier('${supplier.id}')">Delete</button></td>
                                        </tr>
                                    `;
                                });
                            });
                        }

                        function addProduct() {
                            const name = prompt('Product Name:');
                            const sku = prompt('SKU:');
                            const price = prompt('Price:');
                            const stock = prompt('Stock Quantity:');
                            
                            if (name && sku && price && stock) {
                                fetch('/api/products', {
                                    method: 'POST',
                                    headers: {'Content-Type': 'application/json'},
                                    body: JSON.stringify({name, sku, price: parseFloat(price), stock: parseInt(stock)})
                                })
                                .then(() => loadProducts());
                            }
                        }

                        function addOrder() {
                            const orderNumber = 'ORD-' + Date.now();
                            const customer = prompt('Customer Name:');
                            const total = prompt('Total Amount:');
                            
                            if (customer && total) {
                                fetch('/api/orders', {
                                    method: 'POST',
                                    headers: {'Content-Type': 'application/json'},
                                    body: JSON.stringify({orderNumber, customer, total: parseFloat(total), status: 'PENDING'})
                                })
                                .then(() => loadOrders());
                            }
                        }

                        function addSupplier() {
                            const name = prompt('Supplier Name:');
                            const contact = prompt('Contact Person:');
                            const email = prompt('Email:');
                            const phone = prompt('Phone:');
                            
                            if (name) {
                                fetch('/api/suppliers', {
                                    method: 'POST',
                                    headers: {'Content-Type': 'application/json'},
                                    body: JSON.stringify({name, contact, email, phone})
                                })
                                .then(() => loadSuppliers());
                            }
                        }

                        function deleteProduct(id) {
                            if (confirm('Delete this product?')) {
                                fetch('/api/products?id=' + id, {method: 'DELETE'})
                                .then(() => loadProducts());
                            }
                        }

                        function deleteOrder(id) {
                            if (confirm('Delete this order?')) {
                                fetch('/api/orders?id=' + id, {method: 'DELETE'})
                                .then(() => loadOrders());
                            }
                        }

                        function deleteSupplier(id) {
                            if (confirm('Delete this supplier?')) {
                                fetch('/api/suppliers?id=' + id, {method: 'DELETE'})
                                .then(() => loadSuppliers());
                            }
                        }
                    </script>
                </body>
                </html>
            """;
            
            exchange.getResponseHeaders().set("Content-Type", "text/html");
            exchange.sendResponseHeaders(200, response.length());
            OutputStream os = exchange.getResponseBody();
            os.write(response.getBytes());
            os.close();
        }
    }

    static class LoginHandler implements HttpHandler {
        public void handle(HttpExchange exchange) throws IOException {
            if ("POST".equals(exchange.getRequestMethod())) {
                String body = new String(exchange.getRequestBody().readAllBytes());
                String username = extractValue(body, "username");
                String password = extractValue(body, "password");
                
                String response;
                if (users.containsKey(username) && users.get(username).equals(password)) {
                    response = "{\"success\": true, \"user\": \"" + username + "\"}";
                } else {
                    response = "{\"success\": false}";
                }
                
                exchange.getResponseHeaders().set("Content-Type", "application/json");
                exchange.sendResponseHeaders(200, response.length());
                OutputStream os = exchange.getResponseBody();
                os.write(response.getBytes());
                os.close();
            }
        }
    }

    static class ProductHandler implements HttpHandler {
        public void handle(HttpExchange exchange) throws IOException {
            String method = exchange.getRequestMethod();
            String response = "";
            
            if ("GET".equals(method)) {
                response = "[" + String.join(",", products.values().stream()
                    .map(Object::toString).toArray(String[]::new)) + "]";
            } else if ("POST".equals(method)) {
                String body = new String(exchange.getRequestBody().readAllBytes());
                String id = UUID.randomUUID().toString();
                String product = "{\"id\":\"" + id + "\"," + body.substring(1);
                products.put(id, product);
                response = product;
            } else if ("DELETE".equals(method)) {
                String query = exchange.getRequestURI().getQuery();
                String id = query.split("=")[1];
                products.remove(id);
                response = "{\"success\": true}";
            }
            
            exchange.getResponseHeaders().set("Content-Type", "application/json");
            exchange.sendResponseHeaders(200, response.length());
            OutputStream os = exchange.getResponseBody();
            os.write(response.getBytes());
            os.close();
        }
    }

    static class OrderHandler implements HttpHandler {
        public void handle(HttpExchange exchange) throws IOException {
            String method = exchange.getRequestMethod();
            String response = "";
            
            if ("GET".equals(method)) {
                response = "[" + String.join(",", orders.values().stream()
                    .map(Object::toString).toArray(String[]::new)) + "]";
            } else if ("POST".equals(method)) {
                String body = new String(exchange.getRequestBody().readAllBytes());
                String id = UUID.randomUUID().toString();
                String order = "{\"id\":\"" + id + "\"," + body.substring(1);
                orders.put(id, order);
                response = order;
            } else if ("DELETE".equals(method)) {
                String query = exchange.getRequestURI().getQuery();
                String id = query.split("=")[1];
                orders.remove(id);
                response = "{\"success\": true}";
            }
            
            exchange.getResponseHeaders().set("Content-Type", "application/json");
            exchange.sendResponseHeaders(200, response.length());
            OutputStream os = exchange.getResponseBody();
            os.write(response.getBytes());
            os.close();
        }
    }

    static class SupplierHandler implements HttpHandler {
        public void handle(HttpExchange exchange) throws IOException {
            String method = exchange.getRequestMethod();
            String response = "";
            
            if ("GET".equals(method)) {
                response = "[" + String.join(",", suppliers.values().stream()
                    .map(Object::toString).toArray(String[]::new)) + "]";
            } else if ("POST".equals(method)) {
                String body = new String(exchange.getRequestBody().readAllBytes());
                String id = UUID.randomUUID().toString();
                String supplier = "{\"id\":\"" + id + "\"," + body.substring(1);
                suppliers.put(id, supplier);
                response = supplier;
            } else if ("DELETE".equals(method)) {
                String query = exchange.getRequestURI().getQuery();
                String id = query.split("=")[1];
                suppliers.remove(id);
                response = "{\"success\": true}";
            }
            
            exchange.getResponseHeaders().set("Content-Type", "application/json");
            exchange.sendResponseHeaders(200, response.length());
            OutputStream os = exchange.getResponseBody();
            os.write(response.getBytes());
            os.close();
        }
    }

    private static String extractValue(String json, String key) {
        String pattern = "\"" + key + "\":\"";
        int start = json.indexOf(pattern) + pattern.length();
        int end = json.indexOf("\"", start);
        return json.substring(start, end);
    }
}