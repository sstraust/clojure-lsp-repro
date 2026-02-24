(ns typeytypetypetype.examples)


(defn example-linter [{:keys [db uris params reg-diagnostic!]}]
  (reg-diagnostic! {:uri (first uris)
                    :level (:level params)
                    :code "my-org/missing-unit-test"
                    :message "Logic function missing unit test"
                    :source "my-org/codestyle"
                    :range {:row 1 :col 2 :end-row 3 :end-col 4}}))

