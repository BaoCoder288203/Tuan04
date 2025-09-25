<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Danh sách sản phẩm</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            margin: 20px;
            background-color: #f5f5f5;
        }
        .container {
            max-width: 1200px;
            margin: 0 auto;
            background-color: white;
            padding: 20px;
            border-radius: 8px;
            box-shadow: 0 2px 4px rgba(0,0,0,0.1);
        }
        h1 {
            color: #333;
            text-align: center;
            margin-bottom: 30px;
        }
        .product-grid {
            display: grid;
            grid-template-columns: repeat(auto-fill, minmax(250px, 1fr));
            gap: 20px;
            margin-top: 20px;
        }
        .product-card {
            border: 1px solid #ddd;
            border-radius: 8px;
            padding: 15px;
            text-align: center;
            background-color: #fff;
            transition: box-shadow 0.3s ease;
        }
        .product-card:hover {
            box-shadow: 0 4px 8px rgba(0,0,0,0.1);
        }
        .product-image {
            width: 100%;
            height: 200px;
            object-fit: cover;
            border-radius: 4px;
            margin-bottom: 10px;
        }
        .product-name {
            font-size: 16px;
            font-weight: bold;
            color: #333;
            margin-bottom: 8px;
        }
        .product-price {
            font-size: 18px;
            color: #e74c3c;
            font-weight: bold;
        }
        .no-products {
            text-align: center;
            color: #666;
            font-style: italic;
            margin: 40px 0;
        }
        .header-info {
            text-align: center;
            margin-bottom: 20px;
            color: #666;
        }
    </style>
</head>
<body>
    <div class="container">
        <h1>Danh sách sản phẩm</h1>
        
        <div class="header-info">
            <c:choose>
                <c:when test="${not empty products}">
                    <p>Tổng số sản phẩm: <strong>${products.size()}</strong></p>
                </c:when>
                <c:otherwise>
                    <p>Chưa có sản phẩm nào trong hệ thống</p>
                </c:otherwise>
            </c:choose>
        </div>

        <c:choose>
            <c:when test="${not empty products}">
                <div class="product-grid">
                    <c:forEach var="product" items="${products}">
                        <div class="product-card">
                            <c:choose>
                                <c:when test="${not empty product.image}">
                                    <img src="${pageContext.request.contextPath}/images/${product.image}" 
                                         alt="${product.name}" 
                                         class="product-image"
                                         onerror="this.src='${pageContext.request.contextPath}/images/no-image.png'">
                                </c:when>
                                <c:otherwise>
                                    <div class="product-image" style="background-color: #f0f0f0; display: flex; align-items: center; justify-content: center; color: #999;">
                                        Không có hình ảnh
                                    </div>
                                </c:otherwise>
                            </c:choose>
                            
                            <div class="product-name">
                                <c:out value="${product.name}"/>
                            </div>
                            
                            <div class="product-price">
                                <c:out value="${product.price}"/> VNĐ
                            </div>
                        </div>
                    </c:forEach>
                </div>
            </c:when>
            <c:otherwise>
                <div class="no-products">
                    <p>Hiện tại chưa có sản phẩm nào. Vui lòng thêm sản phẩm vào cơ sở dữ liệu.</p>
                </div>
            </c:otherwise>
        </c:choose>
    </div>
</body>
</html>

