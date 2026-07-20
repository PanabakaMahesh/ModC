# Database Design

## User Collection

Fields:

* user_id
* name
* email
* points
* created_at

---

## Coupon Collection

Fields:

* coupon_id
* code
* brand
* description
* expiry_date
* reward_points

---

## Reward Collection

Fields:

* reward_id
* reward_name
* points_required

---

## Transaction Collection

Fields:

* transaction_id
* user_id
* coupon_id
* points_earned
* timestamp

---

## Relationships

User

1 : N

Transaction

N : 1

Coupon

Rewards are associated with Users through redemption transactions.