<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>API REST - Commerce</title>
    <style>
        * { margin: 0; padding: 0; box-sizing: border-box; }
        body {
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            min-height: 100vh;
            padding: 20px;
        }
        .container {
            max-width: 1200px;
            margin: 0 auto;
            background: white;
            border-radius: 10px;
            box-shadow: 0 10px 40px rgba(0,0,0,0.2);
            overflow: hidden;
        }
        .header {
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            color: white;
            padding: 40px;
            text-align: center;
        }
        .header h1 { font-size: 2.5em; margin-bottom: 10px; }
        .header p { font-size: 1.2em; opacity: 0.9; }
        .content { padding: 40px; }
        .section {
            margin-bottom: 40px;
            padding: 20px;
            background: #f8f9fa;
            border-radius: 8px;
            border-left: 4px solid #667eea;
        }
        .section h2 {
            color: #667eea;
            margin-bottom: 15px;
            font-size: 1.8em;
        }
        .endpoint-group {
            margin-bottom: 30px;
        }
        .endpoint-group h3 {
            color: #764ba2;
            margin-bottom: 10px;
            font-size: 1.3em;
        }
        .endpoint {
            background: white;
            padding: 12px 15px;
            margin: 8px 0;
            border-radius: 5px;
            border-left: 3px solid #28a745;
            font-family: 'Courier New', monospace;
            display: flex;
            align-items: center;
        }
        .method {
            background: #28a745;
            color: white;
            padding: 4px 12px;
            border-radius: 4px;
            font-weight: bold;
            margin-right: 15px;
            min-width: 60px;
            text-align: center;
        }
        .method.post { background: #007bff; }
        .method.put { background: #ffc107; color: #333; }
        .method.delete { background: #dc3545; }
        .path { color: #333; flex: 1; }
        .status {
            display: inline-block;
            padding: 8px 16px;
            border-radius: 20px;
            font-weight: bold;
            margin-top: 20px;
        }
        .status.online {
            background: #d4edda;
            color: #155724;
            border: 1px solid #c3e6cb;
        }
        .info-box {
            background: #e7f3ff;
            border: 1px solid #b3d9ff;
            border-radius: 5px;
            padding: 15px;
            margin: 15px 0;
        }
        .info-box strong { color: #004085; }
        .footer {
            text-align: center;
            padding: 20px;
            background: #f8f9fa;
            color: #666;
            font-size: 0.9em;
        }
    </style>
</head>
<body>
    <div class="container">
        <div class="header">
            <h1>🚀 API REST Commerce</h1>
            <p>Backend EJB avec JAX-RS</p>
            <div class="status online">✓ API En ligne</div>
        </div>
        
        <div class="content">
            <div class="section">
                <h2>📊 Informations</h2>
                <div class="info-box">
                    <strong>Base URL:</strong> <%= request.getScheme() + "://" + request.getServerName() + ":" + request.getServerPort() + request.getContextPath() %>/api
                </div>
                <div class="info-box">
                    <strong>Version:</strong> 1.0-SNAPSHOT<br>
                    <strong>Format:</strong> JSON (application/json)<br>
                    <strong>Serveur:</strong> TomEE Plume<br>
                    <strong>Base de données:</strong> PostgreSQL
                </div>
            </div>

            <div class="section">
                <h2>🔗 Endpoints disponibles</h2>
                
                <div class="endpoint-group">
                    <h3>System (Système)</h3>
                    <div class="endpoint">
                        <span class="method">GET</span>
                        <span class="path">/api/system/profiles</span>
                    </div>
                    <div class="endpoint">
                        <span class="method">GET</span>
                        <span class="path">/api/system/roles</span>
                    </div>
                    <div class="endpoint">
                        <span class="method">GET</span>
                        <span class="path">/api/system/permissions</span>
                    </div>
                    <div class="endpoint">
                        <span class="method">GET</span>
                        <span class="path">/api/system/personnes</span>
                    </div>
                    <div class="endpoint">
                        <span class="method">GET</span>
                        <span class="path">/api/system/societes</span>
                    </div>
                    <div class="endpoint">
                        <span class="method post">POST</span>
                        <span class="path">/api/system/security/hash</span>
                    </div>
                </div>

                <div class="endpoint-group">
                    <h3>Inventory (Inventaire)</h3>
                    <div class="endpoint">
                        <span class="method">GET</span>
                        <span class="path">/api/inventory/produits</span>
                    </div>
                    <div class="endpoint">
                        <span class="method">GET</span>
                        <span class="path">/api/inventory/catalogues</span>
                    </div>
                    <div class="endpoint">
                        <span class="method">GET</span>
                        <span class="path">/api/inventory/familles</span>
                    </div>
                    <div class="endpoint">
                        <span class="method">GET</span>
                        <span class="path">/api/inventory/stocks</span>
                    </div>
                </div>

                <div class="endpoint-group">
                    <h3>POS (Point de Vente)</h3>
                    <div class="endpoint">
                        <span class="method">GET</span>
                        <span class="path">/api/pos/ventes</span>
                    </div>
                    <div class="endpoint">
                        <span class="method">GET</span>
                        <span class="path">/api/pos/boutiques</span>
                    </div>
                    <div class="endpoint">
                        <span class="method">GET</span>
                        <span class="path">/api/pos/caisses</span>
                    </div>
                    <div class="endpoint">
                        <span class="method">GET</span>
                        <span class="path">/api/pos/factures</span>
                    </div>
                </div>

                <div class="endpoint-group">
                    <h3>HR (Ressources Humaines)</h3>
                    <div class="endpoint">
                        <span class="method">GET</span>
                        <span class="path">/api/hr/employers</span>
                    </div>
                    <div class="endpoint">
                        <span class="method">GET</span>
                        <span class="path">/api/hr/postes</span>
                    </div>
                    <div class="endpoint">
                        <span class="method">GET</span>
                        <span class="path">/api/hr/salaires</span>
                    </div>
                </div>

                <div class="endpoint-group">
                    <h3>Finance</h3>
                    <div class="endpoint">
                        <span class="method">GET</span>
                        <span class="path">/api/finance/transactions</span>
                    </div>
                    <div class="endpoint">
                        <span class="method">GET</span>
                        <span class="path">/api/finance/rapports</span>
                    </div>
                </div>
            </div>

            <div class="section">
                <h2>📖 Documentation</h2>
                <p>Tous les endpoints CRUD supportent les méthodes HTTP standards:</p>
                <ul style="margin-left: 20px; margin-top: 10px; line-height: 1.8;">
                    <li><strong>GET</strong> /resource - Liste toutes les ressources</li>
                    <li><strong>GET</strong> /resource/{id} - Récupère une ressource par ID</li>
                    <li><strong>POST</strong> /resource - Crée une nouvelle ressource</li>
                    <li><strong>PUT</strong> /resource/{id} - Met à jour une ressource</li>
                    <li><strong>DELETE</strong> /resource/{id} - Supprime une ressource</li>
                </ul>
            </div>
        </div>

        <div class="footer">
            <p>API REST Commerce - Projet Commercial EJB</p>
            <p>Powered by TomEE & Jakarta EE</p>
        </div>
    </div>
</body>
</html>