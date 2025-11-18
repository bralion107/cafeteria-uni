INSERT INTO CATEGORY (id, name) VALUES (1, 'Café'), (2, 'Bebidas frías'), (3, 'Snacks'), (4, 'Tortas');

INSERT INTO PRODUCT (id, name, description, price, image, category_id) VALUES
(1,'Americano','Café negro, clásico y cargado.', 25.00,'/img/americano.jpg',1),
(2,'Capuccino','Espuma cremosa con toque de cacao.', 35.00,'/img/capu.jpg',1),
(3,'Latte vainilla','Suave y dulce.', 38.00,'/img/latte.jpg',1),
(4,'Limonada','Fresca y natural.', 22.00,'/img/limonada.jpg',2),
(5,'Frappé Oreo','Frappé con galleta.', 45.00,'/img/frappe.jpg',2),
(6,'Galleta choco','Galleta artesanal.', 12.00,'/img/galleta.jpg',3),
(7,'Brownie','Brownie casero.', 18.00,'/img/brownie.jpg',3),
(8,'Torta de jamón','Clásica con queso.', 40.00,'/img/torta.jpg',4);
