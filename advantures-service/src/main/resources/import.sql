insert into adventure_categories(name, description)
select 'Vodeni sportovi', 'Aktivnosti na vodi i uz vodu'
where not exists (
    select 1 from adventure_categories ac where ac.name = 'Vodeni sportovi'
);

insert into adventure_categories(name, description)
select 'Planinarenje', 'Ture po planinskim stazama'
where not exists (
    select 1 from adventure_categories ac where ac.name = 'Planinarenje'
);

insert into adventures(title, description, difficulty, base_price, category_id)
select 'Kajak kroz kanjon', 'Poludnevna voznja kajakom kroz kanjon reke.', 'MEDIUM', 45.00, ac.id
from adventure_categories ac
where ac.name = 'Vodeni sportovi'
  and not exists (
      select 1 from adventures a where a.title = 'Kajak kroz kanjon'
  );

insert into adventures(title, description, difficulty, base_price, category_id)
select 'Uspon na vidikovac', 'Jutarnja pesacka tura do vidikovca.', 'EASY', 25.00, ac.id
from adventure_categories ac
where ac.name = 'Planinarenje'
  and not exists (
      select 1 from adventures a where a.title = 'Uspon na vidikovac'
  );

insert into time_slots(adventure_id, start_time, end_time, max_participants, booked_participants)
select a.id, timestamp '2026-05-20 09:00:00', timestamp '2026-05-20 13:00:00', 12, 4
from adventures a
where a.title = 'Kajak kroz kanjon'
  and not exists (
      select 1
      from time_slots ts
      where ts.adventure_id = a.id
        and ts.start_time = timestamp '2026-05-20 09:00:00'
        and ts.end_time = timestamp '2026-05-20 13:00:00'
  );

insert into time_slots(adventure_id, start_time, end_time, max_participants, booked_participants)
select a.id, timestamp '2026-05-22 07:30:00', timestamp '2026-05-22 11:00:00', 20, 5
from adventures a
where a.title = 'Uspon na vidikovac'
  and not exists (
      select 1
      from time_slots ts
      where ts.adventure_id = a.id
        and ts.start_time = timestamp '2026-05-22 07:30:00'
        and ts.end_time = timestamp '2026-05-22 11:00:00'
  );

insert into gear_requirements(adventure_id, item_name, mandatory)
select a.id, 'Prsluk za spasavanje', true
from adventures a
where a.title = 'Kajak kroz kanjon'
  and not exists (
      select 1 from gear_requirements gr where gr.adventure_id = a.id and gr.item_name = 'Prsluk za spasavanje'
  );

insert into gear_requirements(adventure_id, item_name, mandatory)
select a.id, 'Vodootporna jakna', false
from adventures a
where a.title = 'Kajak kroz kanjon'
  and not exists (
      select 1 from gear_requirements gr where gr.adventure_id = a.id and gr.item_name = 'Vodootporna jakna'
  );

insert into gear_requirements(adventure_id, item_name, mandatory)
select a.id, 'Planinarske cipele', true
from adventures a
where a.title = 'Uspon na vidikovac'
  and not exists (
      select 1 from gear_requirements gr where gr.adventure_id = a.id and gr.item_name = 'Planinarske cipele'
  );

insert into adventure_reviews(adventure_id, rating, comment, created_at)
select a.id, 5, 'Odlicna organizacija i prelep kanjon.', timestamp '2026-04-10 11:35:00'
from adventures a
where a.title = 'Kajak kroz kanjon'
  and not exists (
      select 1
      from adventure_reviews ar
      where ar.adventure_id = a.id
        and ar.created_at = timestamp '2026-04-10 11:35:00'
  );

insert into adventure_reviews(adventure_id, rating, comment, created_at)
select a.id, 4, 'Tura je super, ali je voda bila hladna.', timestamp '2026-04-11 10:15:00'
from adventures a
where a.title = 'Kajak kroz kanjon'
  and not exists (
      select 1
      from adventure_reviews ar
      where ar.adventure_id = a.id
        and ar.created_at = timestamp '2026-04-11 10:15:00'
  );

insert into adventure_reviews(adventure_id, rating, comment, created_at)
select a.id, 5, 'Sjajan pogled sa vrha i tempo taman.', timestamp '2026-04-12 09:45:00'
from adventures a
where a.title = 'Uspon na vidikovac'
  and not exists (
      select 1
      from adventure_reviews ar
      where ar.adventure_id = a.id
        and ar.created_at = timestamp '2026-04-12 09:45:00'
  );
