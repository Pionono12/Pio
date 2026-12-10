from config.supabase_config import supabase


def obtener_todas():
    respuesta = (
        supabase
        .table("incidencias")
        .select("*")
        .order("id")
        .execute()
    )

    return respuesta.data


def crear(datos):
    respuesta = (
        supabase
        .table("incidencias")
        .insert(datos)
        .execute()
    )

    return respuesta.data


def obtener_recientes(ultimo_id):
    respuesta = (
        supabase
        .table("incidencias")
        .select("*")
        .gt("id", ultimo_id)
        .order("id")
        .execute()  
    )

    return respuesta.data