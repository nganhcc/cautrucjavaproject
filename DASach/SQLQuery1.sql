create table tbSach(
MaS nchar(10) not null primary key,
TenS nvarchar(50) not null,
NhaXB nvarchar(50) not null,
NgayXB Datetime,
Gia decimal(10,2),
isAvai bit default 1
);

insert into tbSach(mas, tens, nhaxb, ngayxb, gia, isavai) values
('sach1',N'Cua hang thoif gian','tienphong', '2025-11-04 14:22:10', 123.34, 1),
('sach2',N'Chan chau cang','omega', '2024-09-10 10:21:10', 93.5, 1),
('sach3',N'ban ghtoi gian','dan su', '2021-01-05 09:40:04', 225.5, 0),
('sach4',N'Duog ho phahc','tata', '2024-09-10 10:21:10', 90.5, 1),
('sach5',N'Sach muc','mart', '2024-09-10 10:21:10', 45, 0)


select tens from tbsach where isavai=1;

update tbsach set isavai=0 where mas='sach1';

delete from tbsach where mas='sach1';

select * from tbsach;