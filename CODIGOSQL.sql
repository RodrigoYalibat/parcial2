create database Registro_Medico;

use Registro_Medico;

create table Registro_Medico (
	id int identity primary key,
	nombre nvarchar(64),
	telefono int,
	direccion nvarchar(128),
	sangre nvarchar(16),
	alergias nvarchar(256)
);

