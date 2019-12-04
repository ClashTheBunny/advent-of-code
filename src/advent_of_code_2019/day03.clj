(ns advent-of-code-2019.day03
  (:require [clojure.string :as s]
            [clojure.set    :as set-tools]))

(def directions
  {:U [0 1]
   :D [0 -1]
   :L [-1 0]
   :R [1 0]})

(defn parse-wire-segment [seg]
  (let [delta (directions (keyword (str (first seg))))
        length (read-string (s/join "" (rest seg)))]
   {:delta delta
    :length length}))

(defn add-points [list-of-points new-segment]
  (if (= 0 (:length new-segment))
    list-of-points
    (let [start-point (last list-of-points)
          new-point   (into [] (map + start-point (:delta new-segment)))]
      (recur (conj list-of-points new-point) (update new-segment :length dec)))))

(defn extrude [wire]
  (reduce add-points [[0 0]] wire))

(defn parse-wire [wire]
  (-> wire
      (s/split #",")
      (#(map parse-wire-segment %))
      extrude
      (#(into [] %))))

(defn parse-instructions [program]
  (into [] (map parse-wire (s/split-lines program))))

(defn answer1 [input]
  (apply min (map (comp (partial apply +) (partial map #(Math/abs ^long %)))
                  (set-tools/difference (apply set-tools/intersection
                                               (map set (parse-instructions input)))
                                        #{[0 0]}))))

(defn answer2 [input]
  input)
