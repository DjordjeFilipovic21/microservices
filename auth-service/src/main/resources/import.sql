MERGE INTO roles (id, name, description) KEY(id) VALUES
    (1, 'ADMIN', 'Administrator sistema sa punim pristupom.'),
    (2, 'GUEST', 'Gost sistema koji kreira i pregleda sopstvene zahteve.'),
    (3, 'GUIDE', 'Vodic zaduzen za avanture i povezane operacije.');

-- api kljucevi ovim redosledom su:
-- admin-api-key
-- guest-api-key
-- guide-api-key
-- inactive-api-key

MERGE INTO users (id, username, api_key_hash, first_name, last_name, active, created_at) KEY(id) VALUES
    (1, 'admin', 'daed94772d0c7ff44878246e66f4d26f087dd12cf0b11c1d5c04628e433f9495', 'System', 'Admin', TRUE, TIMESTAMP '2026-04-13 10:00:00'),
    (2, 'guest', '93905d9f64bc163d59f9d480c463b92c9cafadf2cd485b67c3072f7255264cbe', 'Demo', 'Guest', TRUE, TIMESTAMP '2026-04-13 10:05:00'),
    (3, 'guide', 'abc2ce038e4d5487eaec467d723e21b179900ee29b735dbee21694a45d865456', 'Demo', 'Guide', TRUE, TIMESTAMP '2026-04-13 10:10:00'),
    (4, 'inactive_guest', '60688b29048f1487dd1bb57800856d8090f019366a950bd70e8ca114628a4009', 'Inactive', 'Guest', FALSE, TIMESTAMP '2026-04-13 10:15:00');

MERGE INTO user_roles (user_id, role_id) KEY(user_id, role_id) VALUES
    (1, 1),
    (1, 2),
    (2, 2),
    (3, 3),
    (4, 2);
