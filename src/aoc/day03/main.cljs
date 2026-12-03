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

;; BETER SOLUTION:

;; Set de toutes les coordonnées [x y] qui contiennent un arbre.
;; Un set s'utilise comme une fonction : (trees [x y]) renvoie [x y] si présent, sinon nil.
(def trees
  (set (for [y (range (count terrain))
             x (range (count (first terrain)))
             :when (= (get-cell x y) \#)] ;; on ne garde que les cases avec un arbre
         [x y])))

;; Idée : chaque carré a un bord du haut formé de 2 arbres sur la même ligne.
;; On parcourt toutes les paires d'arbres, on les prend comme bord du haut,
;; et on vérifie que les 2 coins du bas existent.
(defn count-squares []
  (count (for [[x1 y] trees     ;; coin haut-gauche
               [x2 y2] trees    ;; coin haut-droit candidat
               ;; même ligne, et x2 à droite de x1 (évite les doublons et la paire avec soi-même)
               :when (and (= y y2) (< x1 x2))
               ;; la distance horizontale entre les 2 arbres = côté du carré
               :let [d (- x2 x1)]
               ;; les 2 coins du bas doivent aussi être des arbres
               ;; (hors du terrain => absent du set => nil, donc pas de gestion des bords)
               :when (and (trees [x1 (+ y d)])     ;; coin bas-gauche
                          (trees [x2 (+ y d)]))]   ;; coin bas-droit
           1))) ;; on produit un élément par carré trouvé, puis count les compte

(println count-squares)