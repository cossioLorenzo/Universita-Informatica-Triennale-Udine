%metodo di newton artigianale
function [x,x_hist,h_err,p] = newtonHomeMade(f,df,x0, tol,k_max)

if f(x0) == 0 
    x = x0;
    x_hist = x0;
    h_err = 0;
    return
end
x_hist = NaN(1,k_max+1);
k = 1;
h_err = NaN(1,k_max);
x = x0;
x_hist(1) = x0;
err = tol+1;
while k<=k_max && err>=tol
    x_old = x;
    x = x_old - f(x_old)/df(x_old);
    err = abs(x-x_old);
    h_err(k) = err;
    k = k+1;
    x_hist(k) = x;
end
x_hist = x_hist(1:k);
h_err = h_err(1:k-1);
er_uno = h_err(1:end-1);
er_due = h_err(2:end);
validi = (er_due > 1e-12) & (er_uno > 1e-12);

para = polyfit(log(er_uno(validi)),log(er_due(validi)),1);
p = para(1);
figure;
loglog(er_uno(validi),er_due(validi), 'ro', 'MarkerFaceColor', 'r', 'MarkerSize', 8);
end