Select u.name,SUM(t.amount) AS balance 
from Users u
 JOIN Transactions t
on u.account = t.account
group by u.account,u.name
having balance>10000;
