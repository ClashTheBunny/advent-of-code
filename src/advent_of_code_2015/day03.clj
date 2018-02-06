(ns advent-of-code-2015.day03
  (:require [clojure.string :as s]
            [clojure.pprint :as pp]))
            ;[uncomplicate.neanderthal core native]))

(def direction-map
  {">" [ 1  0]
   "<" [-1  0]
   "v" [ 0 -1]
   "^" [ 0  1]})

(defn parse-map [map-string]
  (replace direction-map (s/split map-string #"")))

(def houses (atom {{:x 0 :y 0} 1}))

(defn visit-houses [map location]
  (let [parsed-map   (parse-map map)
        new-location (+ location (first parsed-map))]
    (println new-location)
    new-location))

(defn count-houses [visited-houses]
  (count visited-houses))
