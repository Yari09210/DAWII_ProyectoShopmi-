-- Crear usuario 'shopmi' con permisos globales

-- Eliminar si ya existe
DROP USER IF EXISTS 'shopmi'@'%';

-- Crear el usuario con su contraseña
CREATE USER 'shopmi'@'%' IDENTIFIED BY 'shopmi';

-- Asignar todos los privilegios sobre todas las bases de datos
GRANT ALL PRIVILEGES ON *.* TO 'shopmi'@'%' WITH GRANT OPTION;

-- Aplicar cambios
FLUSH PRIVILEGES;