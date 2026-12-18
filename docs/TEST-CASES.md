# Manual test checklist

Run these cases after importing and configuring the application. Use a fresh test customer email for each registration test.

1. Customer registration: valid name, email, 10-digit phone, matching password of 8+ chars. Verify redirect to login.
2. Duplicate registration: repeat the same email. Verify friendly validation message.
3. Customer login: correct credentials route to `/customer/dashboard`; incorrect password remains on login.
4. Role check: while signed in as customer, manually open `/admin/dashboard`; expect 403.
5. Admin login: use the demo administrator credentials documented in README.
6. Bike creation: add a bike with a unique registration number and positive daily price.
7. Booking calculation: choose a four-day inclusive range. Verify `total_days=4` and `total_amount=price_per_day*4` in MySQL.
8. Invalid dates: test a past start date and an end date earlier than start. Verify no booking row is created.
9. Overlap: submit two overlapping booking requests for the same bike. Verify the second fails while the first remains PENDING.
10. Cancellation: cancel a future PENDING booking. Verify status CANCELLED; try to cancel a CONFIRMED booking as customer and verify it is not changed.
11. Admin status: update PENDING to CONFIRMED, then COMPLETED. Verify status in customer history.
12. Logout: log out and try a protected customer URL; expect redirect to login.
