select t.id,t.title,c.name as category_name,t.completed from tasks t join categories c on c.id=t.category_id order by t.id;
select c.name,count(t.id) as total,count(t.id) filter(where t.completed) as completed from categories c left join tasks t on t.category_id=c.id group by c.id,c.name order by c.name;
explain (analyze,buffers) select id,title from tasks where category_id=(select id from categories order by id limit 1);
begin;
update tasks set completed=true where id=(select min(id) from tasks);
select id,title,completed from tasks order by id;
rollback;
