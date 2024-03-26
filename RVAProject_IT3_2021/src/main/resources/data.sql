insert into Bolnica(id,naziv,adresa, budzet)
values(nextval('bolnica_seq'),'Opsta bolnica ', 'Bulevar Cara Lazara 55',100000),
(nextval('bolnica_seq'),'Poliklinika', 'Bulevar Evrope 100',10000),
(nextval('bolnica_seq'),'Klinika za neurologiju ', 'Mise Dimitrijevica 50',150000),
(nextval('bolnica_seq'),'Klinika za ocne bolesti', 'Bulevar Kralja Petra 1',180000),
(nextval('bolnica_seq'), 'Klinički centar', 'Bulevar Oslobođenja 100', 250000),
(nextval('bolnica_seq'), 'Specijalna bolnica', 'Ulica Save Kovačevića 15', 120000),
(nextval('bolnica_seq'), 'Bolnica za ortopediju', 'Trg Slobode 20', 180000);


insert into Dijagnoza(id,naziv,opis,oznaka)
values(nextval('dijagnoza_seq'),'Bolesti oka i pripojaka oka', 'Najcesci simptomi su bol i suze u oku','HOOH95'),
(nextval('dijagnoza_seq'),'Bolesti nervnog sistema', 'Najčešći simptomi su glavobolja i trnjenje udova.','GOOG99'),
(nextval('dijagnoza_seq'),'Bolesti sistema za varenje ', 'Najčešći simptomi su nadimanje i mučnina.','048754'),
(nextval('dijagnoza_seq'),'Tumor ', 'Najčešći simptomi su gubitak težine i umor.','KK00U9'),
(nextval('dijagnoza_seq'),'Tuberkuloza ', 'Najčešći simptomi su kašalj i groznica.','AA0033'),
(nextval('dijagnoza_seq'), 'Infekcija respiratornog trakta', 'Najčešći simptomi su kašalj, temperatura i otežano disanje.', 'IRT123'),
(nextval('dijagnoza_seq'), 'Hipertenzija', 'Najčešći simptomi su glavobolja i vrtoglavica.', 'HIP456'),
(nextval('dijagnoza_seq'), 'Dijabetes', 'Najčešći simptomi su pojačana žeđ, učestalo mokrenje i umor.', 'DIJ789');





insert into Odeljenje(id,naziv,lokacija,bolnica)
values(nextval('odeljenje_seq'),'Opsta hirurgija', 'Prvi sprat ',1),
(nextval('odeljenje_seq'),'Otorinolaringologija', 'Drugi sprat',2),
(nextval('odeljenje_seq'),'Patologija ', 'Treci sprat',3),
(nextval('odeljenje_seq'),'Trancfuzija', 'cetvrti sprat',4),
(nextval('odeljenje_seq'), 'Kardiologija', 'Prizemlje', 1),
(nextval('odeljenje_seq'), 'Ginekologija', 'Prvi sprat', 2),
(nextval('odeljenje_seq'), 'Hematologija', 'Drugi sprat', 3);


insert into Pacijent(id,ime,prezime,zdr_osiguranje,datum_rodjenja,odeljenje,dijagnoza)
values(nextval('pacijent_seq'),'Mirko','Mirkovic', true,to_date('01.03.2023.','dd.mm.yyyy.'),1,1),
(nextval('pacijent_seq'),'Janko ','Jankovic', true,to_date('22.01.2023.','dd.mm.yyyy.'),1,2),

(nextval('pacijent_seq'),'Sanja','Jovanovic', false,to_date('19.02.2024.','dd.mm.yyyy.'),2,2),

(nextval('pacijent_seq'),'Jelena ','Markovic', true,to_date('01.03.2022.','dd.mm.yyyy.'),5,3),

(nextval('pacijent_seq'),'Katarina','Minic', false,to_date('20.01.2022.','dd.mm.yyyy.'),3,4),

(nextval('pacijent_seq'),'Stefan','Stefanovic', false,to_date('24.07.2022.','dd.mm.yyyy.'),4,2),

(nextval('pacijent_seq'), 'Marko', 'Marković', true, to_date('2000-10-20', 'YYYY-MM-DD'), 2, 5),
(nextval('pacijent_seq'), 'Jovana', 'Jovanović', false, to_date('1995-07-03', 'YYYY-MM-DD'), 5, 3);
