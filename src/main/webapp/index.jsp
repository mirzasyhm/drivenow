<%@ include file="header.jsp" %>

<!-- Hero Section needs to break out of the container from header.jsp temporarily, 
     but for simplicity in this structure we will keep it inside or adjust styling.
     To keep header simple, we'll just put a banner here. -->

<div class="p-5 mb-4 bg-light rounded-3 text-center" style="background: url('https://images.unsplash.com/photo-1492144534655-ae79c964c9d7?auto=format&fit=crop&w=1920&q=80') center/cover no-repeat; color: white; text-shadow: 1px 1px 3px black;">
    <div class="container-fluid py-5">
        <h1 class="display-5 fw-bold">Drive Your Dream</h1>
        <p class="col-md-8 fs-4 mx-auto">Premium car rentals at affordable prices. Choose from our wide range of vehicles for your next adventure.</p>
        <a href="cars" class="btn btn-primary btn-lg" type="button">Browse Cars</a>
    </div>
</div>

<div class="row text-center">
    <div class="col-lg-4">
        <h2>Easy Booking</h2>
        <p>Book your car in just a few clicks using our seamless online platform.</p>
    </div>
    <div class="col-lg-4">
        <h2>Best Rates</h2>
        <p>We offer competitive daily rates with no hidden fees.</p>
    </div>
    <div class="col-lg-4">
        <h2>24/7 Support</h2>
        <p>Our team is here to assist you anytime, anywhere.</p>
    </div>
</div>

<%@ include file="footer.jsp" %>
