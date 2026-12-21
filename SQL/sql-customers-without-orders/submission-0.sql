-- Write your query below
SELECT C.name from customers c left join orders o ON c.id= o.customer_id where o.customer_id IS NULL;
