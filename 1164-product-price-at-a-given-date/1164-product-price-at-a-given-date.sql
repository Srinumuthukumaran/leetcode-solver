SELECT product_id,new_price AS price
FROM Products
WHERE(product_id,change_date) IN(
    SELECT product_id,MAX(change_date)/*Return MAX_DATE of product_id 1,2 < 2019-08-16*/
    FROM Products
    WHERE change_date<='2019-08-16'
    GROUP BY product_id
)

UNION /*Combine both result into single table remove duplicates*/

SELECT product_id,10 AS price /*This return product_id [3] with base price 10*/
FROM Products
WHERE product_id NOT IN( /*product_id-->3 is not present in the below query */ 
    SELECT product_id   /*This returns the product_id which are under '2019-8-16' */
    FROM Products
    WHERE change_date <= '2019-08-16'
    /*OUTPUT--> product_id [1,2] (3 is not present under '2019-8-16'*/
)

