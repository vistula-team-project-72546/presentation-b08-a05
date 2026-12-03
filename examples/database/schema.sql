create table categories (
 id bigint generated always as identity primary key,
 name varchar(80) not null unique check (length(trim(name))>0)
);
create table tasks (
 id bigint generated always as identity primary key,
 title varchar(200) not null check(length(trim(title))>0),
 description varchar(3000) not null default '',
 completed boolean not null default false,
 category_id bigint not null references categories(id),
 version bigint not null default 0 check(version>=0)
);
create index tasks_category_id_idx on tasks(category_id);
create table task_events (
 id bigint generated always as identity primary key,
 task_id bigint not null references tasks(id) on delete cascade,
 action varchar(30) not null,
 occurred_at timestamptz not null default current_timestamp
);
create index task_events_task_id_idx on task_events(task_id);
insert into categories(name) values ('University'),('Work'),('Personal');
insert into tasks(title,description,category_id) select 'Explain a foreign key','Show how a task refers to a category.',id from categories where name='University';
