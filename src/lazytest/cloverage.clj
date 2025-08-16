(ns lazytest.cloverage
  (:require
   [cloverage.coverage :as c]
   [lazytest.runner :refer [run-tests]]
   [lazytest.results :refer [summarize]]
   [lazytest.config :refer [->config]]))

(def default-opts
  {:runner :lazytest
   :output "target/coverage"
   :html? true
   :summary? true
   :colorize? true
   :low-watermark 50
   :high-watermark 80
   :fail-threshold 0})

(defmethod c/runner-fn :lazytest [opts]
  (fn [test-nses]
    (let [test-ns-symbols (map symbol test-nses)]
      (doseq [ns-sym test-ns-symbols]
        (require ns-sym))
      (let [config (->config {})
            results (run-tests test-ns-symbols config)
            summary (summarize results)]
        {:errors (:fail summary)}))))

(defn run [& {:as opts}]
  (let [opts-map (merge default-opts
                        ;; Here we would ideally call into lazytest to get the same paths
                        {:src-ns-path ["src"]
                         :test-ns-path ["test"]
                         :test-ns-regex [#".*-test"]}
                        opts)]
    (c/run-main [opts-map] {})))

(defn -main [& args]
  (apply c/-main (concat ["--runner" "lazytest"] args)))
