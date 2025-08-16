(ns example-test
  (:require
   [example :refer [is-even]]
   [lazytest.core :refer [defdescribe expect it]]))

(defdescribe is-even-test
  (it "true for even numbers"
      (expect (true? (is-even 2)))))
  ;; intentionally not testing for odd numbers to get uncovered branch
