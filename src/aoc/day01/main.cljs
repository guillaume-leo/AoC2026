(ns aoc.day01.main
  (:require ["fs" :as fs]
            [clojure.string :as str]))

(def numbers
  (->> (fs/readFileSync "src/aoc/day01/data.txt" "utf8")
       str/split-lines
       (mapv parse-long)))

(def numberTable 
  (let [table (atom {})]
    (doseq [n numbers]
      (if (= (get @table n) nil)
        (swap! table assoc n 0)
        (swap! table update n inc)))
    (sort-by val > @table)))

(println (reduce * (map key (take 3 numberTable))))
