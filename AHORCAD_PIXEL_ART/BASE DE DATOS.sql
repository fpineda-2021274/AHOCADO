drop database if exists DB_juego;
create database DB_Juego;
use DB_Juego;

create table Usuario(
	codigoUsuario int auto_increment,
    nombre varchar(252),
    apellido varchar(252),
    correo varchar(252),
    pass varchar(252),
    primary key PK_usuarios (codigoUsuario)
);

create table Palabra(
	codigoPalabra int auto_increment,
    palabra varchar(252),
    pista1 varchar(252),
    pista2 varchar(252),
    pista3 varchar(252),
    primary key PK_palabra (codigoPalabra)
);

DELIMITER //
create procedure sp_AgregarUsuario(
    _nombre varchar(252),
    _apellido varchar(252),
    _correo varchar(252),
    _pass varchar(252)
)
	begin
		insert into Usuario(nombre, apellido, correo, pass)
			value(_nombre, _apellido, _correo, _pass);
    end //
DELIMITER ;
call sp_AgregarUsuario('eduardo','lopez','lowfade@gmail.com','123');
call sp_AgregarUsuario('pineda','pineda','fpineda@gmail.com','123');
call sp_AgregarUsuario('eduardo','hor','horhor@gmail.com','123');
call sp_AgregarUsuario('hugo','muralles','abejorro@gmail.com','123');
call sp_AgregarUsuario('arocha','mendez','mapachin@gmail.com','123');
call sp_AgregarUsuario('regil','estrada','cebollin@gmail.com','123');

DELIMITER //
create procedure sp_VerUsuarios()
	begin
		select codigoUsuario, nombre, apellido, corre, pass from usuario;
    end //
DELIMITER ;
-- call sp_VerUsuarios();

DELIMITER //

DELIMITER //
create procedure sp_BuscarUsuario(idUser int)
	begin
		select codigoUsuario, nombre, apellido, corre, pass from usuario
			where codigoUsuario = idUser;
    end //
DELIMITER ;

DELIMITER //
create procedure sp_EliminarUsuario(idUser int)
	begin
		delete from usuario
			where codigoUsuario = idUser;
    end//
DELIMITER ;

-- call sp_EliminarUsuario(1);

DELIMITER //
create procedure sp_ActualizarUsuario (
    _codigoUsuario int,
    _nombre varchar(252),
    _apellido varchar(252),
    _correo varchar(252),
    _pass varchar(252)
)
	begin
		update usuario
        set nombre = _nombre,
			apellido = _apellido,
            correo = _correo,
            pass = _pass
            where codigoUsuario = _codigoUsuario;			
    end//
DELIMITER ;
call sp_ActualizarUsuario(2,'pineda','pineda','fpineda@gmail.com','123');

delimiter //
create procedure sp_agregarpalabra(
    _palabra varchar(252),
    _pista1 varchar(252),
    _pista2 varchar(252),
    _pista3 varchar(252)
)
    begin
        insert into palabra(palabra, pista1, pista2, pista3)
            value(_palabra, _pista1, _pista2, _pista3);
    end //
delimiter ;
call sp_agregarpalabra('mariposa','insecto','alas coloridas','vuela en jardines');
call sp_agregarpalabra('elefante','animal grande','trompa larga','vive en sabana');
call sp_agregarpalabra('computador','máquina','procesa datos','usa electricidad');
call sp_agregarpalabra('cocodrilo','reptil','vive en ríos','tiene dientes filosos');
call sp_agregarpalabra('sandwich','comida','pan relleno','rápido de preparar');
call sp_agregarpalabra('jirafona','animal','cuello largo','vive en áfrica');
call sp_agregarpalabra('volcanico','naturaleza','montaña','erupción de lava');
call sp_agregarpalabra('esmeralda','piedra preciosa','verde','muy valiosa');
call sp_agregarpalabra('camisetas','ropa','algodón','se usa en verano');
call sp_agregarpalabra('astronauta','profesión','espacio','traje especial');
call sp_agregarpalabra('carretera','camino','autos','asfalto');
call sp_agregarpalabra('murcielago','animal','vuela','nocturno');
call sp_agregarpalabra('pantallas','tecnología','televisor','dispositivo visual');
call sp_agregarpalabra('cangrejos','animal','tenazas','mariscos');
call sp_agregarpalabra('microscopio','instrumento','ciencia','mira lo pequeño');
call sp_agregarpalabra('universos','espacio','estrellas','planetas');
call sp_agregarpalabra('camisones','ropa','para dormir','muy cómoda');
call sp_agregarpalabra('orquideas','flores','decoración','colores vivos');
call sp_agregarpalabra('girasoles','plantas','amarillas','siguen al sol');
call sp_agregarpalabra('escaleras','subir','escalones','arquitectura');


delimiter //
create procedure sp_verpalabras()
    begin
        select codigopalabra, palabra, pista1, pista2, pista3 from palabra;
    end //
delimiter ;
call sp_verpalabras();

delimiter //
create procedure sp_buscarlapalabra(idpalabra int)
    begin
        select codigopalabra, palabra, pista1, pista2, pista3 from palabra
            where codigopalabra = idpalabra;
    end //
delimiter ;
call sp_buscarpalabra(1)

delimiter //
create procedure sp_eliminarpalabra(idpalabra int)
    begin
        delete from palabra
            where codigopalabra = idpalabra;
    end//
delimiter ;
call sp_eliminarpalabra(1);
delimiter //
create procedure sp_actualizarpalabra (
    _codigopalabra int,
    _palabra varchar(252),
    _pista1 varchar(252),
    _pista2 varchar(252),
    _pista3 varchar(252)
)
    begin
        update palabra
        set palabra = _palabra,
            pista1 = _pista1,
            pista2 = _pista2,
            pista3 = _pista3
            where codigopalabra = _codigopalabra;			
    end//
delimiter ;
