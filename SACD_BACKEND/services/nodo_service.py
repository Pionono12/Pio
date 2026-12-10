nodos_activos = []


def registrar_nodo(identificador):

    if not identificador:
        raise ValueError("El identificador es obligatorio")

    if identificador not in nodos_activos:
        nodos_activos.append(identificador)

    return identificador


def listar_nodos():
    return nodos_activos