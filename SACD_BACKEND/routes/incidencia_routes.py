from flask import Blueprint, jsonify, request
from services.incidencias_service import (
    listar_incidencias,
    registrar_incidencia,
    listar_incidencias_recientes
)

incidencia_bp = Blueprint("incidencias", __name__)


@incidencia_bp.route("/api/incidentes", methods=["GET"])
def obtener_incidencias():
    try:
        incidencias = listar_incidencias()

        return jsonify(incidencias), 200

    except Exception as e:
        return jsonify({"error": str(e)}), 500

@incidencia_bp.route("/api/incidentes", methods=["POST"])
def crear_incidencia():
    try:
        datos = request.get_json()
        incidencia = registrar_incidencia(datos)

        return jsonify(incidencia), 201

    except ValueError as e:
        return jsonify({ "error": str(e)}), 400
       
    except Exception as e:
        return jsonify({ "error": str(e) }), 500
    
@incidencia_bp.route("/api/incidentes/recientes", methods=["GET"])
def obtener_incidencias_recientes():
    try:
        ultimo_id = request.args.get("ultimo_id", default=0, type=int)

        incidencias = listar_incidencias_recientes(ultimo_id)

        return jsonify(incidencias), 200

    except Exception as e:
        return jsonify({
            "error": str(e)
        }), 500

