DROP TRIGGER IF EXISTS `before_update_producto02`;
CREATE DEFINER=`admin`@`%` TRIGGER `before_update_producto02`
BEFORE UPDATE ON `producto` FOR EACH ROW
BEGIN
    if old.preciocompra <> new.preciocompra THEN
	begin
   	   set new.patito = NOW();
       insert into bitacora(descripcion)
       values(concat("preciocompra antes ",old.preciocompra," despues",new.preciocompra," en idproducto=",new.idproducto));
    end;
    end if;
     if old.idcategoria <> new.idcategoria THEN
		set new.patito = NOW();
		insert into bitacora(descripcion)
		values(concat("idcategoria antes: ",old.idcategoria," despues: ",new.idcategoria," en ",new.idproducto));
    end if;
end