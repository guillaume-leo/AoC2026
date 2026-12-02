(ns aoc.day02.main)

(def cycle-seq (cycle [\r \o \y \g \b \v]))
(def input "gorbbogrvgvbgbroobvrrbrvgobboborobbgrbbgrooobovbbgobrbrobrrbrboooorvrrborogvgrbobbovgboogorbbobbvobvrbgvroogvrogbgrvggrbvrovrbgbovorbgovbvobvbrbgogrovbobobgobgovgvovvvgvvvrrrbbggbgvooovvbgroggoboobvvbgbboorobvbvobgbbbbvrbobgbvrrbbrrvvboobvrbgvbobovobgovvgbvgvovbggvvovrggbrrborggrbrrorvogbrobrggoorogvgbrvbobogggoborrggrgbvobbogobgvovbvvvobvorvgobrbogorovbgvvbbobbgrrogrogbrrggoorovbbboobvvoorvggbbogovbbovgbrovgobvgrrrovgogggbobbooovvbbbrgogobggoovgrbbvgvbogrggogbrvogvbgbbrvvvvbboorboorrbbgorbgorrorrvgoobbbvbooooggvborgbgggbgorogbvbgogvvbobvbbbbogogvvovgvrbggbggrovooooobvbbgboobobvbvgrogovbbvbvrbgovoorbogorbrobggrggooovbbbrogbvgoboorgvbrogoogrgrgoovorororbvorvvrggbbvbrgvboovovrborggrbvbbgboooogvbborrrbvvrvrrrogvborobvrboorrrgbogooogorbrbbgrvgvbbvrvbbgovggrogbvbbbgvgroogoovbbbvvoorvvorroobobvoogbrorrobovgobbgbovbroovvggvroggovbbbvvbbovogogbgoogrgbvbrrogvvororvrbgoovbrrgobvoobvgoogrvborbgbbgrorbgvoorgoboobgvvvvgvbbbovobroorvgbbbbovgbvbvgrgbvbovbrbgbbrvvrgrgooooorbbobgorvgoogvgrrovvrbobrbbvrgbrvrvrvgboobvrrbgbvggggoovbbbbrovvbgbroboboborggbrgbgobrogboorrrbbvgvboorr")

;; Returns the position of the next waypoint of color `value`, after `pos`.
;; There is no `return` in Clojure: a function returns the value of its last
;; expression. Here the last expression is the `if`, so `walk` returns the value
;; of the branch taken (p).
(defn walk [pos value]
  (let [p (inc pos)]                ; p = the next waypoint (just a name for (inc pos))
    (if (= (nth cycle-seq p) value) ; is it the color we are looking for?
      p                             ; yes → return p (the new position)
      (recur p value))))            ; no → try again from p (returns nothing yet, just loops)

;; reduce = a loop that keeps one result and updates it for each element:
;;   position = 0
;;   for each letter in input:
;;     position = (walk position letter)   ; the value returned becomes the new position
;; The robot starts at 0 and only moves forward, so its final position
;; is also the total distance traveled.
(println (reduce walk 0 input))