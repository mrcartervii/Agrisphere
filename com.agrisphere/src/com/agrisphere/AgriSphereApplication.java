package com.agrisphere;

import com.agrisphere.service.*;
import com.agrisphere.repository.*;
import com.agrisphere.controller.*;
import com.agrisphere.model.*;
import com.sun.net.httpserver.HttpServer;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.util.List;
import java.time.LocalDateTime;
import java.util.concurrent.Executors;
import java.util.logging.Logger;

public class AgriSphereApplication {
    private static final Logger logger = Logger.getLogger(AgriSphereApplication.class.getName());
    private static HttpServer server;

    public static void main(String[] args) {
        try {
            logger.info("Starting AgriSphere Global Platform...");

            // Initialize repositories
            UserRepository userRepository = new UserRepository();
            // Add a default test user
            User testUser = new User();
            testUser.setEmail("admin@agrisphere.com");
            testUser.setFirstName("Global");
            testUser.setLastName("Admin");
            testUser.setRole(UserRole.ADMIN);
            testUser.setCompanyName("AgriSphere HQ");
            testUser.setCountry("Kenya");
            testUser.setContinent("Africa");
            // UserService.register will handle password hashing
            UserService tempUserService = new UserService(userRepository);
            if (!userRepository.existsByEmail("admin@agrisphere.com")) {
                tempUserService.register(testUser, "password123");
            }
            ProductRepository productRepository = new ProductRepository();
            // Add sample products
            Product p1 = new Product();
            p1.setName("Ethiopian Harrar Coffee");
            p1.setCategory("Coffee Beans");
            p1.setOriginCountry("Ethiopia");
            p1.setOriginContinent("Africa");
            p1.setPricePerUnit(18.50);
            p1.setUnit("kg");
            p1.setQualityGrade("PREMIUM");
            p1.setOrganic(true);
            p1.setQuantity(1200);
            p1.setImages(List.of("/product_coffee_beans_1775656430572.png"));
            productRepository.save(p1);

            Product p2 = new Product();
            p2.setName("Hass Avocados (Export Grade)");
            p2.setCategory("Fruits");
            p2.setOriginCountry("Kenya");
            p2.setOriginContinent("Africa");
            p2.setPricePerUnit(2.75);
            p2.setUnit("unit");
            p2.setQualityGrade("A");
            p2.setOrganic(false);
            p2.setQuantity(5000);
            productRepository.save(p2);

            Product p3 = new Product();
            p3.setName("Golden Winter Wheat");
            p3.setCategory("Grains");
            p3.setOriginCountry("Ukraine");
            p3.setOriginContinent("Europe");
            p3.setPricePerUnit(0.45);
            p3.setUnit("kg");
            p3.setQualityGrade("STANDARD");
            p3.setOrganic(true);
            p3.setQuantity(150000);
            p3.setImages(List.of("/product_wheat_grains_1775657221022.png"));
            productRepository.save(p3);

            // New Products
            Product p4 = new Product();
            p4.setName("Premium Thai Jasmine Rice");
            p4.setCategory("Grains");
            p4.setOriginCountry("Thailand");
            p4.setOriginContinent("Asia");
            p4.setPricePerUnit(1.20);
            p4.setUnit("kg");
            p4.setQualityGrade("PREMIUM");
            p4.setOrganic(false);
            p4.setQuantity(25000);
            p4.setImages(List.of("/product_jasmine_rice_1776069056071.png"));
            productRepository.save(p4);

            Product p5 = new Product();
            p5.setName("Brazilian Export Soybeans");
            p5.setCategory("Grains");
            p5.setOriginCountry("Brazil");
            p5.setOriginContinent("South America");
            p5.setPricePerUnit(0.55);
            p5.setUnit("kg");
            p5.setQualityGrade("A");
            p5.setOrganic(false);
            p5.setQuantity(500000);
            p5.setImages(List.of("/product_brazilian_soybeans_1776069075095.png"));
            productRepository.save(p5);

            Product p6 = new Product();
            p6.setName("Traditional French Brie");
            p6.setCategory("Dairy");
            p6.setOriginCountry("France");
            p6.setOriginContinent("Europe");
            p6.setPricePerUnit(12.50);
            p6.setUnit("unit");
            p6.setQualityGrade("PREMIUM");
            p6.setOrganic(true);
            p6.setQuantity(200);
            p6.setImages(List.of("/product_french_cheese_1776069095026.png"));
            productRepository.save(p6);

            Product p7 = new Product();
            p7.setName("Boran Beef Cattle (Live)");
            p7.setCategory("Livestock");
            p7.setOriginCountry("Kenya");
            p7.setOriginContinent("Africa");
            p7.setPricePerUnit(850.00);
            p7.setUnit("head");
            p7.setQualityGrade("PRIME");
            p7.setOrganic(true);
            p7.setQuantity(50);
            p7.setImages(List.of("/product_boran_cattle.png"));
            productRepository.save(p7);

            Product p8 = new Product();
            p8.setName("High-Yield Hybrid Maize Seeds");
            p8.setCategory("Seeds");
            p8.setOriginCountry("USA");
            p8.setOriginContinent("North America");
            p8.setPricePerUnit(45.00);
            p8.setUnit("bag");
            p8.setQualityGrade("CERTIFIED");
            p8.setOrganic(false);
            p8.setQuantity(1000);
            p8.setImages(List.of("/product_maize_seeds.png"));
            productRepository.save(p8);

            Product p9 = new Product();
            p9.setName("Organic NPK Fertilizer");
            p9.setCategory("Fertilizers");
            p9.setOriginCountry("Netherlands");
            p9.setOriginContinent("Europe");
            p9.setPricePerUnit(35.00);
            p9.setUnit("bag");
            p9.setQualityGrade("STANDARD");
            p9.setOrganic(true);
            p9.setQuantity(5000);
            p9.setImages(List.of("/product_fertilizer.png"));
            productRepository.save(p9);

            Product p10 = new Product();
            p10.setName("Indian Alphonso Mangoes");
            p10.setCategory("Fruits");
            p10.setOriginCountry("India");
            p10.setOriginContinent("Asia");
            p10.setPricePerUnit(4.50);
            p10.setUnit("kg");
            p10.setQualityGrade("PREMIUM");
            p10.setOrganic(true);
            p10.setQuantity(500);
            p10.setImages(List.of("/product_mangoes.png"));
            productRepository.save(p10);

            Product p11 = new Product();
            p11.setName("Canadian Grade A Maple Syrup");
            p11.setCategory("Syrup");
            p11.setOriginCountry("Canada");
            p11.setOriginContinent("North America");
            p11.setPricePerUnit(22.00);
            p11.setUnit("litre");
            p11.setQualityGrade("A");
            p11.setOrganic(true);
            p11.setQuantity(1500);
            p11.setImages(List.of("/product_maple_syrup.png"));
            productRepository.save(p11);

            Product p12 = new Product();
            p12.setName("Australian Merino Wool Raw");
            p12.setCategory("Livestock Products");
            p12.setOriginCountry("Australia");
            p12.setOriginContinent("Oceania");
            p12.setPricePerUnit(15.75);
            p12.setUnit("kg");
            p12.setQualityGrade("SUPER_FINE");
            p12.setOrganic(false);
            p12.setQuantity(10000);
            p12.setImages(List.of("/product_wool.png"));
            productRepository.save(p12);

            Product p13 = new Product();
            p13.setName("South African Rooibos Tea");
            p13.setCategory("Beverages");
            p13.setOriginCountry("South Africa");
            p13.setOriginContinent("Africa");
            p13.setPricePerUnit(32.00);
            p13.setUnit("kg");
            p13.setQualityGrade("PREMIUM");
            p13.setOrganic(true);
            p13.setQuantity(2500);
            p13.setImages(List.of("/product_rooibos.png"));
            productRepository.save(p13);

            Product p14 = new Product();
            p14.setName("Vietnamese Black Pepper");
            p14.setCategory("Spices");
            p14.setOriginCountry("Vietnam");
            p14.setOriginContinent("Asia");
            p14.setPricePerUnit(8.50);
            p14.setUnit("kg");
            p14.setQualityGrade("BOLD");
            p14.setOrganic(false);
            p14.setQuantity(8000);
            p14.setImages(List.of("/product_pepper.png"));
            productRepository.save(p14);

            Product p15 = new Product();
            p15.setName("Argentine Sunflower Oil");
            p15.setCategory("Oils");
            p15.setOriginCountry("Argentina");
            p15.setOriginContinent("South America");
            p15.setPricePerUnit(1.80);
            p15.setUnit("litre");
            p15.setQualityGrade("A");
            p15.setOrganic(false);
            p15.setQuantity(20000);
            p15.setImages(List.of("/product_sunflower_oil.png"));
            productRepository.save(p15);
            OrderRepository orderRepository = new OrderRepository();
            LogisticsRepository logisticsRepository = new LogisticsRepository();
            InventoryRepository inventoryRepository = new InventoryRepository();
            MessageRepository messageRepository = new MessageRepository();
            TransactionRepository transactionRepository = new TransactionRepository();

            // Initialize services
            UserService userService = new UserService(userRepository);
            MarketplaceService marketplaceService = new MarketplaceService(productRepository, orderRepository);
            LogisticsService logisticsService = new LogisticsService(logisticsRepository);
            AIDemandForecastService aiDemandForecastService = new AIDemandForecastService(orderRepository, productRepository);
            MessageService messageService = new MessageService(messageRepository, userRepository);
            PaymentService paymentService = new PaymentService(transactionRepository);
            
            // Add historical orders for AI Forecast
            Order historical1 = new Order();
            historical1.setBuyerId(testUser.getId());
            historical1.setSellerId(2L);
            historical1.setStatus(OrderStatus.DELIVERED);
            historical1.setCreatedAt(java.time.LocalDateTime.now().minusDays(10));
            OrderItem item1 = new OrderItem();
            item1.setProductId(p2.getId()); // Hass Avocados
            item1.setQuantity(500);
            item1.setUnitPrice(2.75);
            historical1.getItems().add(item1);
            historical1.setTotalAmount(500 * 2.75);
            orderRepository.save(historical1);

            Order historical2 = new Order();
            historical2.setBuyerId(3L);
            historical2.setSellerId(4L);
            historical2.setStatus(OrderStatus.DELIVERED);
            historical2.setCreatedAt(java.time.LocalDateTime.now().minusDays(5));
            OrderItem item2 = new OrderItem();
            item2.setProductId(p2.getId()); // Hass Avocados
            item2.setQuantity(800);
            item2.setUnitPrice(2.75);
            historical2.getItems().add(item2);
            historical2.setTotalAmount(800 * 2.75);
            orderRepository.save(historical2);
            
            // Add sample shipments
            LogisticsShipment s1 = new LogisticsShipment();
            s1.setOrderId(1L);
            s1.setOrigin("Addis Ababa, Ethiopia");
            s1.setDestination("Rotterdam, Netherlands");
            s1.setStatus(ShipmentStatus.IN_TRANSIT);
            s1.setCarrier("Maersk Line");
            s1.setTrackingNumber("MAEU123456");
            s1.setEstimatedArrival(LocalDateTime.now().plusDays(12));
            logisticsRepository.save(s1);
            
            logisticsService.addTrackingEvent(s1.getId(), "Addis Ababa", "DISPATCHED", "Goods cleared for export");
            logisticsService.addTrackingEvent(s1.getId(), "Port of Djibouti", "ARRIVED", "Container loading in progress");
            logisticsService.addTrackingEvent(s1.getId(), "Port of Djibouti", "DEPARTED", "Vessel: Maersk Nairobi");

            LogisticsShipment s2 = new LogisticsShipment();
            s2.setOrderId(2L);
            s2.setOrigin("Odessa, Ukraine");
            s2.setDestination("Alexandria, Egypt");
            s2.setStatus(ShipmentStatus.DELIVERED);
            s2.setCarrier("CMA CGM");
            s2.setTrackingNumber("CMAC789012");
            s2.setEstimatedArrival(LocalDateTime.now().minusDays(2));
            logisticsRepository.save(s2);
            
            logisticsService.addTrackingEvent(s2.getId(), "Alexandria", "DELIVERED", "Handover completed at Port of Alexandria");

            SMEService smeService = new SMEService(inventoryRepository, orderRepository);
            
            // Add sample inventory items
            InventoryItem inv1 = new InventoryItem();
            inv1.setBusinessId(testUser.getId());
            inv1.setProductName("Organic Avocados");
            inv1.setQuantityOnHand(500);
            inv1.setUnit("kg");
            inv1.setUnitCost(2.50);
            inv1.setReorderPoint(100);
            inv1.setStorageLocation("Warehouse A");
            smeService.addInventoryItem(inv1);
            
            InventoryItem inv2 = new InventoryItem();
            inv2.setBusinessId(testUser.getId());
            inv2.setProductName("Premium Coffee Beans");
            inv2.setQuantityOnHand(45);
            inv2.setUnit("bags");
            inv2.setUnitCost(15.00);
            inv2.setReorderPoint(50); // Low stock!
            inv2.setStorageLocation("Cold Storage 1");
            smeService.addInventoryItem(inv2);
            
            ExportService exportService = new ExportService(orderRepository);

            // Initialize controllers
            MarketplaceController marketplaceController = new MarketplaceController(marketplaceService, userService);
            LogisticsController logisticsController = new LogisticsController(logisticsService);
            SMEController smeController = new SMEController(smeService);
            ExportController exportController = new ExportController(exportService);
            AuthController authController = new AuthController(userService);
            AIForecastController aiForecastController = new AIForecastController(aiDemandForecastService);
            MessageController messageController = new MessageController(messageService);
            PaymentController paymentController = new PaymentController(paymentService);

            // Start HTTP server
            server = HttpServer.create(new InetSocketAddress(8080), 0);

            // Register endpoints
            server.createContext("/api/auth", authController);
            server.createContext("/api/marketplace", marketplaceController);
            server.createContext("/api/logistics", logisticsController);
            server.createContext("/api/sme", smeController);
            server.createContext("/api/export", exportController);
            server.createContext("/api/forecast", aiForecastController);
            server.createContext("/api/messages", messageController);
            server.createContext("/api/payments", paymentController);
            server.createContext("/api/health", exchange -> {
                String response = "{\"status\":\"AgriSphere Global is running\"}";
                exchange.getResponseHeaders().set("Content-Type", "application/json");
                exchange.sendResponseHeaders(200, response.getBytes().length);
                exchange.getResponseBody().write(response.getBytes());
                exchange.getResponseBody().close();
            });

            // Static file handler for frontend
            server.createContext("/", exchange -> {
                String path = exchange.getRequestURI().getPath();
                if (path.equals("/")) path = "/login.html";
                
                File file = new File("public" + path);
                if (!file.exists() && new File("com.agrisphere/public" + path).exists()) {
                    file = new File("com.agrisphere/public" + path);
                }
                
                if (file.exists() && !file.isDirectory()) {
                    String contentType = getContentType(path);
                    exchange.getResponseHeaders().set("Content-Type", contentType);
                    byte[] fileBytes = Files.readAllBytes(file.toPath());
                    exchange.sendResponseHeaders(200, fileBytes.length);
                    try (OutputStream os = exchange.getResponseBody()) {
                        os.write(fileBytes);
                    }
                } else {
                    String response = "404 (Not Found)";
                    exchange.sendResponseHeaders(404, response.length());
                    try (OutputStream os = exchange.getResponseBody()) {
                        os.write(response.getBytes());
                    }
                }
            });

            server.setExecutor(Executors.newCachedThreadPool());
            server.start();

            logger.info("AgriSphere Global Platform started on port 8080");
            logger.info("API endpoints available at http://localhost:8080/api/");

            // Add shutdown hook
            Runtime.getRuntime().addShutdownHook(new Thread(() -> {
                logger.info("Shutting down AgriSphere Global...");
                if (server != null) {
                    server.stop(0);
                }
            }));

        } catch (IOException e) {
            logger.severe("Failed to start server: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private static String getContentType(String path) {
        if (path.endsWith(".html")) return "text/html";
        if (path.endsWith(".css")) return "text/css";
        if (path.endsWith(".js")) return "text/javascript";
        if (path.endsWith(".png")) return "image/png";
        if (path.endsWith(".jpg") || path.endsWith(".jpeg")) return "image/jpeg";
        return "text/plain";
    }
}
