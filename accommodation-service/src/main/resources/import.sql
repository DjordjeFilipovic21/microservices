merge into addresses (id, city, postal_code, street, country)
key (id)
values
    (1, 'Zlatibor', '31315', 'Borova 12', 'Srbija'),
    (2, 'Tara', '31250', 'Planinska 7', 'Srbija');

merge into facilities (id, name, fixed_price_increment)
key (id)
values
    (1, 'Privatni bazen', 35.00),
    (2, 'Solarni tus', 10.00);

merge into units (id, name, type, base_price_per_night, address_id)
key (id)
values
    (1, 'Eco Koliba Tara', 'CABIN', 80.00, 2),
    (2, 'Forest Camp Sator', 'TENT', 45.00, 1);

merge into unit_facilities (unit_id, facility_id)
key (unit_id, facility_id)
values
    (1, 1),
    (1, 2),
    (2, 2);

merge into price_tiers (id, unit_id, start_date, end_date, multiplier)
key (id)
values
    (1, 1, date '2026-07-01', date '2026-07-31', 1.50),
    (2, 2, date '2026-08-01', date '2026-08-31', 1.20);

merge into availability_calendar (id, unit_id, blocked_from, blocked_to, reason)
key (id)
values
    (1, 1, date '2026-07-10', date '2026-07-14', 'Redovno odrzavanje');

alter table addresses alter column id restart with 100;
alter table facilities alter column id restart with 100;
alter table units alter column id restart with 100;
alter table price_tiers alter column id restart with 100;
alter table availability_calendar alter column id restart with 100;
