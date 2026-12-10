from repositiories.incidencias_repositiories import obtener_todas , crear , obtener_recientes

def listar_incidencias():
    incidencias = obtener_todas()
    return incidencias


def registrar_incidencia(datos):

    if not datos.get("titulo"):
        raise ValueError("El título es obligatorio")

    if not datos.get("nodo_origen"):
        raise ValueError("El nodo de origen es obligatorio")

    prioridades_validas = [
        "baja",
        "media",
        "alta",
        "critica"
    ]

    if datos.get("prioridad") not in prioridades_validas:
        raise ValueError("Prioridad no válida")

    return crear(datos)


def listar_incidencias_recientes(ultimo_id):
    return obtener_recientes(ultimo_id)