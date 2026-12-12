# Write your MySQL query statement below
select 
    DISTINCT l1.num as ConsecutiveNums
from 
    (Logs l1 join Logs l2) join Logs l3 
on 
    l1.id+1=l2.id && l1.id+2=l3.id
where
    (l1.num=l2.num) && (l1.num=l3.num);