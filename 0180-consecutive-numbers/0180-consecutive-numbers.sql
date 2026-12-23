# Write your MySQL query statement below
SELECT DISTINCT l1.num AS ConsecutiveNums
FROM Logs l1
JOIN Logs l2 ON
l2.id = l1.id+1 
JOIN Logs l3 ON
l3.id = l1.id+2
WHERE l1.num = l2.num AND l2.num = l3.num

/*
DISTINCT is used to remove duplicates
If four 1 appears it return first three 1's id AS [1]
In next iteration it returns next three 1's id AS [2]
To avoid this we use DISTINCE in this problem

l1.id --> 1 [In id 1 the value is 1]
l2.id --> 2 [In id 2 the value is 1]
l3.id --> 3 [In id 3 the value is 1]

WHERE condition
   1=1 AND 1=1 [l1.num = l2.num AND l2.num = l3.num]
*/
