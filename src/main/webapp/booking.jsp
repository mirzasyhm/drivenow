<%@ include file="header.jsp" %>

<div class="container my-5">
    <div class="row justify-content-center">
        <div class="col-md-8">
            <div class="card">
                <div class="card-header bg-primary text-white">
                    <h4>Complete Your Booking</h4>
                </div>
                <div class="card-body">
                    <div class="row">
                        <div class="col-md-6">
                            <h5>Car Details</h5>
                            <p><strong>Make:</strong> ${car.make}</p>
                            <p><strong>Model:</strong> ${car.model}</p>
                            <p><strong>Rate:</strong> $${car.dailyRate} / day</p>
                            <img src="${not empty car.imageUrl ? car.imageUrl : 'https://via.placeholder.com/350x200'}" class="img-fluid rounded mb-3">
                        </div>
                        <div class="col-md-6">
                            <form action="book" method="post">
                                <input type="hidden" name="carId" value="${car.carId}">
                                
                                <div class="mb-3">
                                    <label for="startDate" class="form-label">Pick-up Date</label>
                                    <input type="date" class="form-control" id="startDate" name="startDate" required>
                                </div>
                                
                                <div class="mb-3">
                                    <label for="endDate" class="form-label">Return Date</label>
                                    <input type="date" class="form-control" id="endDate" name="endDate" required>
                                </div>

                                <div class="alert alert-info">
                                    Total price will be calculated upon confirmation.
                                </div>

                                <button type="submit" class="btn btn-success w-100">Confirm Booking</button>
                                <a href="cars" class="btn btn-secondary w-100 mt-2">Cancel</a>
                            </form>
                        </div>
                    </div>
                </div>
            </div>
        </div>
    </div>
</div>

<script>
    // Simple date validation to prevent past dates
    document.addEventListener('DOMContentLoaded', function() {
        const today = new Date().toISOString().split('T')[0];
        document.getElementById('startDate').setAttribute('min', today);
        document.getElementById('endDate').setAttribute('min', today);
    });
</script>

<%@ include file="footer.jsp" %>
