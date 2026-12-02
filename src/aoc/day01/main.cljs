;; Declares the namespace (the "module") and imports dependencies:
;; - "fs": the Node.js module for reading files
;; - clojure.string: string functions, available via str/
(ns aoc.day01.main
  (:require ["fs" :as fs]
            [clojure.string :as str]))

;; Reads the file and turns it into a vector of numbers.
;; ->> passes the result of each line as the last argument of the next one.
(def numbers
  (->> (fs/readFileSync "src/aoc/day01/data.txt" "utf8") ; file content, as a single string
       str/split-lines                                   ; split into a list of lines
       (mapv parse-long)))                               ; convert each line to a number → vector

;; Version 1 (with an atom): counts how many times each number appears,
;; then sorts from most frequent to least frequent.
;; Note: here the counter starts at 0 for the first occurrence.
(def number-table
  (let [table (atom {})]                  ; local mutable table, empty at first
    (doseq [n numbers]                    ; for each number n in the list...
      (if (= (get @table n) nil)          ; ...if n is not in the table yet
        (swap! table assoc n 0)           ;    add it with the value 0
        (swap! table update n inc)))      ;    otherwise increment its value
    (sort-by val > @table)))              ; last expression = value returned by the let:
                                          ; [number count] pairs sorted by descending count

;; Version 2 (no atom, more idiomatic): same thing with reduce.
;; The counter starts at 1 here, but the sort order is the same.
(def better-number-table
  (->> numbers
       ;; reduce starts from {} and, for each n, returns a new map
       ;; where the count of n is increased by 1.
       ;; (fnil inc 0) = inc, but replaces nil with 0 (when n is not in the map yet).
       (reduce (fn [table n] (update table n (fnil inc 0))) {})
       ;; sorts the [number count] pairs by count (val), from largest to smallest
       (sort-by val >)))

;; Result: multiplies together the 3 most frequent numbers.
(println (reduce *                            ; 4. multiply the numbers together
                 (map key                     ; 3. keep only the numbers (the keys)
                      (take 3                 ; 2. keep the first 3 pairs
                            better-number-table)))) ; 1. pairs sorted by frequency
