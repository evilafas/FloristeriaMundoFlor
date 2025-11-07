#language: es

Característica: Como usuario de la pagina quiero probar agregar productos al carritos

  Escenario: Agregar producto
    Dado que el usuario se encuentre en la pagina web
    Cuando agregue un producto de la categoria agradecimientos
    Entonces deberia ser visible la validacion "MDF 00015"