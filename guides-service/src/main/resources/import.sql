insert into guide_profiles(full_name, biography, rating, email, phone)
select 'Marko Markovic', 'Licencirani planinarski vodic sa 7 godina iskustva.', 4.70, 'marko@guide.rs', '+38161111222'
where not exists (
    select 1 from guide_profiles gp where gp.email = 'marko@guide.rs'
);
insert into guide_profiles(full_name, biography, rating, email, phone)
select 'Ivana Jovic', 'Instruktor kajaka i spasilac na vodi.', 4.90, 'ivana@guide.rs', '+38163123456'
where not exists (
    select 1 from guide_profiles gp where gp.email = 'ivana@guide.rs'
);
insert into languages(name)
select 'Engleski'
where not exists (
    select 1 from languages l where l.name = 'Engleski'
);
insert into languages(name)
select 'Srpski'
where not exists (
    select 1 from languages l where l.name = 'Srpski'
);
insert into languages(name)
select 'Italijanski'
where not exists (
    select 1 from languages l where l.name = 'Italijanski'
);
insert into guide_languages(guide_id, language_id, primary_language)
select g.id, l.id, true
from guide_profiles g
join languages l on l.name = 'Srpski'
where g.email = 'marko@guide.rs'
  and not exists (
      select 1 from guide_languages gl where gl.guide_id = g.id and gl.language_id = l.id
  );
insert into guide_languages(guide_id, language_id, primary_language)
select g.id, l.id, false
from guide_profiles g
join languages l on l.name = 'Engleski'
where g.email = 'marko@guide.rs'
  and not exists (
      select 1 from guide_languages gl where gl.guide_id = g.id and gl.language_id = l.id
  );
insert into guide_languages(guide_id, language_id, primary_language)
select g.id, l.id, true
from guide_profiles g
join languages l on l.name = 'Srpski'
where g.email = 'ivana@guide.rs'
  and not exists (
      select 1 from guide_languages gl where gl.guide_id = g.id and gl.language_id = l.id
  );
insert into guide_languages(guide_id, language_id, primary_language)
select g.id, l.id, false
from guide_profiles g
join languages l on l.name = 'Engleski'
where g.email = 'ivana@guide.rs'
  and not exists (
      select 1 from guide_languages gl where gl.guide_id = g.id and gl.language_id = l.id
  );
insert into certifications(guide_id, certification_name, expiration_date)
select g.id, 'Gorska sluzba', date '2027-03-31'
from guide_profiles g
where g.email = 'marko@guide.rs'
  and not exists (
      select 1
      from certifications c
      where c.guide_id = g.id
        and c.certification_name = 'Gorska sluzba'
        and c.expiration_date = date '2027-03-31'
  );
insert into certifications(guide_id, certification_name, expiration_date)
select g.id, 'Prva pomoc', date '2026-11-15'
from guide_profiles g
where g.email = 'marko@guide.rs'
  and not exists (
      select 1
      from certifications c
      where c.guide_id = g.id
        and c.certification_name = 'Prva pomoc'
        and c.expiration_date = date '2026-11-15'
  );
insert into certifications(guide_id, certification_name, expiration_date)
select g.id, 'Water Rescue', date '2027-08-20'
from guide_profiles g
where g.email = 'ivana@guide.rs'
  and not exists (
      select 1
      from certifications c
      where c.guide_id = g.id
        and c.certification_name = 'Water Rescue'
        and c.expiration_date = date '2027-08-20'
  );
