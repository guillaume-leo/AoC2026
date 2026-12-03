(ns aoc.day03.main
  (:require ["fs" :as fs]
            [clojure.string :as str]))

(def terrain 
  (->> (fs/readFileSync "src/aoc/day03/input.txt" "utf8")
       str/split-lines
       (mapv vec)))

(defn get-cell [x y]
  (->   (get terrain y)
        (get x)))

(defn is-tree [x y]
  (= (get-cell x y) \#))

(defn is-square-tree [[x y] dist]
  (let [x2 (+ x dist)
        y2 (+ y dist)]
    (and (is-tree x y)
         (is-tree x2 y)
         (is-tree x y2)
         (is-tree x2 y2))))

(defn count-square-trees []
  (let [h (count terrain) ;; array.length
        w (count (first terrain))] ;; array[0].length
    (reduce (fn [acc [pos dist]]
              (if (is-square-tree pos dist)
                (inc acc)
                acc))
            0
            (for [y    (range h)
                  x    (range w)
                  dist (range 1 (inc (min (- w x) (- h y))))]
              [[x y] dist]))))

(println (count-square-trees))