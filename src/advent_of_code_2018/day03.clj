(ns advent-of-code-2018.day03
  (:require [clojure.string :as s]))

(defn parse-claims [boxid-strings]
  (->> boxid-strings
      s/split-lines
      (map s/trim)
      (map (partial re-matches  #"#(\d*) @ (\d+),(\d+): (\d+)x(\d+)"))
      (map #(flatten (list (first %) (map read-string (rest %)))))
      (map (fn [claim] (into {} (map #(hash-map %1 %2) [:orig :claim-number :start-x :start-y :lengh-x :lengh-y] claim))))))

(defn find-overlap [claims]
  )
