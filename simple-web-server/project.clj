(defproject simple-web-server "0.1.0-SNAPSHOT"
  :description "A simple Clojure web server"
  :dependencies [[org.clojure/clojure "1.11.1"]
                 [ring/ring-core "1.13.0"]
                 [ring/ring-jetty-adapter "1.13.0"]
                 [ring/ring-defaults "0.7.0"]
                 [compojure "1.7.1"]]
  :main simple-web-server.core
  :aot [simple-web-server.core])
