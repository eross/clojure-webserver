(ns simple-web-server.core
  (:require [ring.adapter.jetty :as jetty]
            [compojure.core :refer [defroutes GET]]
            [compojure.route :as route]))

(defn home-handler [_]
  {:status 200
   :headers {"Content-Type" "text/html"}
   :body "<h1>Hello from Clojure!</h1><p>This is a simple web server using Ring and Compojure.</p>"})

(defn about-handler [_]
  {:status 200
   :headers {"Content-Type" "text/plain"}
   :body "About page: Powered by Clojure."})

(defroutes app-routes
  (GET "/" [] home-handler)
  (GET "/about" [] about-handler)
  (route/not-found "<h1>Page not found</h1>"))

(def app app-routes)  ;; Direct use, no defaults middleware

(defn -main [& args]
  (let [port (Integer/parseInt (or (first args) "3000"))]
    (jetty/run-jetty app {:port port :join? false})
    (println (str "Server started on http://localhost:" port))))