(ns inputlooptest.inputlooptest
  (:gen-class))

(defn greet
  "Callable entry point to the application."
  [data]
  (println (str "Hello, " (or (:name data) "World") "!")))

(defn get-input [prompt]
  (println prompt)
  (read-line))

(defn input-loop [_]
  (loop [in (get-input "Please add input.")]
    (greet {:name in})
    (if (= in "exit")
     (println "goodbye.")
     (recur (get-input "Please add more input.")))))

(defn -main
  "I don't do a whole lot ... yet."
  [& args]
  args)
