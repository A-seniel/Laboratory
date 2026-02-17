from decimal import Decimal, getcontext

# Set precision high enough
getcontext().prec = 28

# 1. 0.1 + 0.2 (17 decimal places)
result = 0.1 + 0.2
print("0.1 + 0.2 (float): {:.17f}".format(result))

# 2. Sum 0.1 one hundred times
sum_value = 0.0
for _ in range(100):
    sum_value += 0.1

print("Sum of 0.1 added 100 times (float): {:.17f}".format(sum_value))

# 3. Using Decimal
a = Decimal("0.1")
b = Decimal("0.2")
decimal_result = a + b
print("0.1 + 0.2 (Decimal):", decimal_result)

decimal_sum = Decimal("0.0")
for _ in range(100):
    decimal_sum += Decimal("0.1")

print("Sum of 0.1 added 100 times (Decimal):", decimal_sum)