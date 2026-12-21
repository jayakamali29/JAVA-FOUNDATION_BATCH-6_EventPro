USE EventProDB;

-- 1. Venue Details
CREATE OR REPLACE VIEW vw_VenueDetails AS
SELECT * FROM Venue;

-- 2. Event Details with Venue Name
CREATE OR REPLACE VIEW vw_EventDetails AS
SELECT e.EventID, e.EventName, v.VenueName,
       v.City, e.EventDate, e.TicketsSold, e.Status
FROM `Event` e
JOIN Venue v ON e.VenueID = v.VenueID;

-- 3. Attendee Details
CREATE OR REPLACE VIEW vw_AttendeeDetails AS
SELECT AttendeeID, FirstName, LastName, Email
FROM Attendee;

-- 4. Ticket Details
CREATE OR REPLACE VIEW vw_TicketDetails AS
SELECT t.TicketID, e.EventName,
       a.FirstName, a.LastName,
       t.TicketType, t.Price, t.PurchaseDate
FROM Ticket t
JOIN `Event` e ON t.EventID = e.EventID
JOIN Attendee a ON t.AttendeeID = a.AttendeeID;

-- 5. VIP Tickets
CREATE OR REPLACE VIEW vw_VIPTickets AS
SELECT * FROM Ticket
WHERE TicketType = 'VIP';

-- 6. General Tickets
CREATE OR REPLACE VIEW vw_GeneralTickets AS
SELECT * FROM Ticket
WHERE TicketType = 'General';

-- 7. Vendor Details
CREATE OR REPLACE VIEW vw_VendorDetails AS
SELECT * FROM Vendor;

-- 8. Vendor Booking Details
CREATE OR REPLACE VIEW vw_VendorBookingDetails AS
SELECT vb.BookingID, e.EventName,
       v.VendorName, v.ServiceType,
       vb.BookingDate, vb.Cost
FROM VendorBooking vb
JOIN `Event` e ON vb.EventID = e.EventID
JOIN Vendor v ON vb.VendorID = v.VendorID;

-- 9. Event-wise Ticket Count
CREATE OR REPLACE VIEW vw_EventTicketCount AS
SELECT e.EventID, e.EventName,
       COUNT(t.TicketID) AS TotalTickets
FROM `Event` e
LEFT JOIN Ticket t ON e.EventID = t.EventID
GROUP BY e.EventID, e.EventName;

-- 10. Event-wise Ticket Revenue
CREATE OR REPLACE VIEW vw_EventRevenue AS
SELECT e.EventID, e.EventName,
       COALESCE(SUM(t.Price), 0) AS TotalRevenue
FROM `Event` e
LEFT JOIN Ticket t ON e.EventID = t.EventID
GROUP BY e.EventID, e.EventName;