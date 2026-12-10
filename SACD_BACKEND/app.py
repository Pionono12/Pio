from flask import Flask
from flask_cors import CORS
from routes.nodo_routes import nodo_bp
from routes.incidencia_routes import incidencia_bp



app = Flask(__name__)

CORS(app)

app.register_blueprint(incidencia_bp)
app.register_blueprint(nodo_bp)


if __name__ == "__main__":
    app.run(debug=True, port=5000)