<%@ include file="header.jsp" %>

<div class="container my-5">
    <h2 class="mb-4">My Rental History</h2>
    
    <div class="card shadow-sm">
        <div class="card-body p-0">
            <table class="table table-hover mb-0">
                <thead class="table-dark">
                    <tr>
                        <th>ID</th>
                        <th>Car</th>
                        <th>Start Date</th>
                        <th>End Date</th>
                        <th>Total Price</th>
                        <th>Status</th>
                        <th>Booked On</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach var="rental" items="${rentals}">
                        <tr>
                            <td>#${rental.rentalId}</td>
                            <td><strong>${rental.carModelName}</strong></td>
                            <td>${rental.startDate}</td>
                            <td>${rental.endDate}</td>
                            <td>$${rental.totalPrice}</td>
                            <td>
                                <c:choose>
                                    <c:when test="${rental.status == 'ACTIVE'}">
                                        <span class="badge bg-success">Paid / Active</span>
                                    </c:when>
                                    <c:when test="${rental.status == 'PENDING'}">
                                        <span class="badge bg-warning text-dark">Pending Payment</span>
                                    </c:when>
                                    <c:otherwise>
                                        <span class="badge bg-secondary">${rental.status}</span>
                                    </c:otherwise>
                                </c:choose>
                            </td>
                            <td>${rental.createdAt}</td>
                        </tr>
                    </c:forEach>
                    <c:if test="${empty rentals}">
                        <tr>
                            <td colspan="7" class="text-center py-4">You haven't rented any cars yet. <a href="cars">Rent one now!</a></td>
                        </tr>
                    </c:if>
                </tbody>
            </table>
        </div>
    </div>
</div>

<%@ include file="footer.jsp" %>
