merge into workers (id, first_name, last_name, email, specialty)
key (id)
values
    (1, 'Milan', 'Jovanovic', 'milan.jovanovic@eco.rs', 'ELECTRICIAN'),
    (2, 'Jelena', 'Petrovic', 'jelena.petrovic@eco.rs', 'CLEANER');

merge into maintenance_tasks (id, name, description, estimated_duration, required_specialty)
key (id)
values
    (1, 'Generalno ciscenje', 'Dubinsko ciscenje jedinice posle duzeg boravka.', 180, 'CLEANER'),
    (2, 'Popravka rasvete', 'Provera i zamena osvetljenja u jedinici.', 60, 'ELECTRICIAN');

merge into work_orders (id, unit_id, worker_id, task_id, status, scheduled_date, completion_date, note)
key (id)
values
    (1, 1, 2, 1, 'PENDING', date '2026-07-09', null, 'Priprema za novu sezonu'),
    (2, 2, 1, 2, 'COMPLETED', date '2026-06-15', date '2026-06-15', 'Zamenjena led rasveta');

merge into maintenance_logs (id, unit_id, work_order_id, description, logged_at)
key (id)
values
    (1, 2, 2, 'Zavrsena popravka rasvete i testirana instalacija.', TIMESTAMP '2026-06-15 14:30:00');

alter table workers alter column id restart with 100;
alter table maintenance_tasks alter column id restart with 100;
alter table work_orders alter column id restart with 100;
alter table maintenance_logs alter column id restart with 100;
