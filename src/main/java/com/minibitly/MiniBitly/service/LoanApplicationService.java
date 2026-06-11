package com.minibitly.MiniBitly.service;


import com.minibitly.MiniBitly.dto.LoanRequestDTO;
import com.minibitly.MiniBitly.model.Loan;
import com.minibitly.MiniBitly.model.Payment;
import com.minibitly.MiniBitly.repository.LoanRepository;
import com.minibitly.MiniBitly.repository.PaymentRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class LoanApplicationService {

    private final LoanRepository loanRepository;
    private final PaymentRepository paymentRepository;

    public String processRawInput(String input){
        String[] words = input.split(" ");
        String type = words[0];

        if (type.equals("LOAN")){
            String bankName = words[1];
            String borrowerName = words[2];
            double principal = Double.parseDouble(words[3]);
            int tenure = Integer.parseInt(words[4]);
            double rateOfInterest = Double.parseDouble(words[5]);
            double interest = principal * tenure * (rateOfInterest/100);
            double payableAmount = principal + interest;
            double emi = Math.ceil(payableAmount / (tenure * 12));

            Loan loan = new Loan();

            if (loanRepository.findByBankNameAndBorrowerName(bankName, borrowerName).isPresent()) {
                return "Loan already exists for " + borrowerName + " with " + bankName;
            }

            loan.setBankName(bankName);
            loan.setBorrowerName(borrowerName);
            loan.setTenure(tenure);
            loan.setRateOfInterest(rateOfInterest);
            loan.setInterest(interest);
            loan.setPayableAmount(payableAmount);
            loan.setPrincipal(principal);
            loan.setEmi(emi);

            loanRepository.save(loan);
            return "Loan created for " + borrowerName + " with " + bankName;
        }

        else if (type.equals("PAYMENT")){
            String bankName = words[1];
            String borrowerName = words[2];
            double lumpSumAmount = Double.parseDouble(words[3]);
            int emiNo = Integer.parseInt(words[4]);

            Payment payment = new Payment();

            payment.setBankName(bankName);
            payment.setBorrowerName(borrowerName);
            payment.setEmiNumber(emiNo);
            payment.setLumpSumAmount(lumpSumAmount);

            paymentRepository.save(payment);
            return "Payment recorded for " + borrowerName;
        }

        else if (type.equals("BALANCE")){
            String bankName = words[1];
            String borrowerName = words[2];
            int emiNo = Integer.parseInt(words[3]);

            Loan loan = loanRepository.findByBankNameAndBorrowerName(bankName, borrowerName)
                    .orElseThrow(() -> new RuntimeException("Loan not found"));

            List<Payment> pastPayments = paymentRepository.findByBankNameAndBorrowerNameAndEmiNumberLessThanEqual(bankName, borrowerName,  emiNo);

            double totalLumpSumPaid = 0;
            for (Payment p : pastPayments) {
                totalLumpSumPaid += p.getLumpSumAmount();
            }

            double amountPaidViaEmis = emiNo * loan.getEmi();
            double totalAmountPaid = amountPaidViaEmis + totalLumpSumPaid;

            if (totalAmountPaid > loan.getPayableAmount()) {
                totalAmountPaid = loan.getPayableAmount();
            }

            double remainingAmount = loan.getPayableAmount() - totalAmountPaid;
            int emisLeft = (int) Math.ceil(remainingAmount / loan.getEmi());

            System.out.println(bankName + " " + borrowerName + " " + (int)totalAmountPaid + " " + emisLeft);
            return (bankName + " " + borrowerName + " " + (int)totalAmountPaid + " " + emisLeft);

        }

        return null;
    }
}
