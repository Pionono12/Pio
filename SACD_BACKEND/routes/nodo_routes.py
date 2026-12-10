from flask import Blueprint, jsonify, request

from services.nodo_service import (
    registrar_nodo,
    listar_nodos
)


nodo_bp = Blueprint("nodos", __name__)


@nodo_bp.route("/api/nodos", methods=["POST"])
def crear_nodo():

    try:
        datos = request.get_json()

        identificador = datos.get("identificador")

        nodo = registrar_nodo(identificador)

        return jsonify({
            "identificador": nodo
        }), 201

    except ValueError as e:
        return jsonify({
            "error": str(e)
        }), 400

    except Exception as e:
        return jsonify({
            "error": str(e)
        }), 500


@nodo_bp.route("/api/nodos", methods=["GET"])
def obtener_nodos():

    try:
        nodos = listar_nodos()

        return jsonify(nodos), 200

    except Exception as e:
        return jsonify({
            "error": str(e)
        }), 500