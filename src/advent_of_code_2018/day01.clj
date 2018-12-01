(ns advent-of-code-2018.day01
  (:require [clojure.string :as s]))

(defn parse-freqs [freqs]
  (map read-string (s/split-lines freqs)))

(defn sum-freqs [freqs]
  (reduce + freqs))

(defn repeat-freq? [freqs]
  (first (first (filter 
                  #(= 2 (second %))
                  (first (drop-while 
                            #(< (apply max (vals %)) 2)
                            (reductions #(update-in %1 [%2] (fnil inc 0))
                                        {0 1} 
                                        (reductions + (cycle freqs)))))))))
