# API Design

## Get Coupons

Endpoint:

GET /api/coupons

Response:

[
{
"id":1,
"code":"GPAY50",
"brand":"Google Pay",
"expiry":"2026-12-31"
}
]

---

## Get User Points

Endpoint:

GET /api/users/{id}/points

Response:

{
"userId":1,
"points":500
}

---

## Redeem Reward

Endpoint:

POST /api/redeem

Request:

{
"userId":1,
"rewardId":10
}

Response:

{
"status":"success"
}

---

## Admin Add Coupon

Endpoint:

POST /api/admin/coupon

Request:

{
"code":"AMAZON100",
"brand":"Amazon",
"expiry":"2026-12-31"
}

Response:

{
"status":"created"
}