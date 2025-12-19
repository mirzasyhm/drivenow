<%@ include file="header.jsp" %>

<div class="container my-5">
    <h2 class="text-center mb-4">Our Fleet</h2>
    
    <div class="row">
        <c:forEach var="car" items="${cars}">
            <div class="col-md-4 mb-4">
                <div class="card card-car h-100 shadow-sm">
                    <!-- Placeholder image logic if no real image exists -->
                    <img src="${not empty car.imageUrl ? car.imageUrl : 'https://via.placeholder.com/350x200?text=Car'}" class="card-img-top" alt="${car.make} ${car.model}" style="height: 200px; object-fit: cover;">
                    <div class="card-body d-flex flex-column">
                        <h5 class="card-title">${car.make} ${car.model}</h5>
                        <p class="card-text text-muted">${car.category}</p>
                        <p class="card-text">${car.description}</p>
                        <div class="mt-auto">
                            <h4 class="text-primary">$${car.dailyRate} <small class="text-muted fs-6">/ day</small></h4>
                            <a href="book?carId=${car.carId}" class="btn btn-primary w-100 mt-2">Book Now</a>
                        </div>
                    </div>
                </div>
            </div>
        </c:forEach>
        
        <c:if test="${empty cars}">
            <div class="col-12 text-center">
                <p class="lead">No cars available at the moment. Please check back later.</p>
            </div>
        </c:if>
    </div>
</div>

<%@ include file="footer.jsp" %>
